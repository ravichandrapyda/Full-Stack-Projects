package com.example.Vasudeva.Service;

import com.example.Vasudeva.Contact;
import com.example.Vasudeva.repo.ContactRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;

import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;

@Service
@Slf4j
@Transactional(rollbackOn = Exception.class)
@RequiredArgsConstructor
public class ContactService {

    private final ContactRepo contactRepo;

    public Page<Contact> getAllContacts(int page, int size) {

        return contactRepo.findAll(PageRequest.of(page, size, Sort.by("name")));

    }

    public Contact getContact(String email) {
        return contactRepo.findById(email).orElseThrow(() -> new RuntimeException("Contact not found"));

    }

    public Contact createContact(Contact contact) {
        return contactRepo.save(contact);

    }

    public void deleteContact(Contact contact) {

        contactRepo.delete(contact);
    }

    public String uploadPhoto(String id, MultipartFile file) {

        Contact contact = getContact(id);

        String imageurl = photoFunction.apply(id, file);

        contact.setImageurl(imageurl);

        contactRepo.save(contact);

        return imageurl;
    }

    private final Function<String, String> fileExtension =
            filename -> Optional.ofNullable(filename)
                    .filter(name -> name.contains("."))
                    .map(name -> "." + name.substring(name.lastIndexOf(".") + 1))
                    .orElse(".png");


    private final BiFunction<String, MultipartFile, String> photoFunction =
            (id, image) -> {

                String filename = id + fileExtension.apply(image.getOriginalFilename());

                try {

                    Path fileStorageLocation =
                            Paths.get(PHOTO_DIRECTORY).toAbsolutePath().normalize();

                    if (!Files.exists(fileStorageLocation)) {
                        Files.createDirectories(fileStorageLocation);
                    }

                    Files.copy(
                            image.getInputStream(),
                            fileStorageLocation.resolve(filename),
                            REPLACE_EXISTING
                    );

                    return ServletUriComponentsBuilder
                            .fromCurrentContextPath()
                            .path("/contacts/image/" + filename)
                            .toUriString();

                } catch (Exception exception) {
                    throw new RuntimeException("Unable to save image", exception);
                }

