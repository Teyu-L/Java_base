package ru.urfu.student.project.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import ru.urfu.student.project.exception.DocumentStorageException;
import ru.urfu.student.project.model.Document;
import ru.urfu.student.project.model.DocumentStatus;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class DocumentService {
    private final File storageFile;
    private final ObjectMapper objectMapper;
    private final List<Document> documents = new ArrayList<>();

    public DocumentService(String storagePath) {
        this.storageFile = new File(Objects.requireNonNull(storagePath, "Путь к файлу не может быть null"));
        this.objectMapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    }

    public void load() throws DocumentStorageException {
        if (!storageFile.exists()) {
            return;
        }
        try {
            List<Document> loaded = objectMapper.readValue(storageFile, new TypeReference<>() {});
            documents.clear();
            if (loaded != null) {
                documents.addAll(loaded);
            }
        } catch (IOException e) {
            throw new DocumentStorageException(
                    "Не удалось загрузить документы из файла: " + storageFile.getPath(), e);
        }
    }

    public void save() throws DocumentStorageException {
        try {
            File parent = storageFile.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            objectMapper.writeValue(storageFile, documents);
        } catch (IOException e) {
            throw new DocumentStorageException(
                    "Не удалось сохранить документы в файл: " + storageFile.getPath(), e);
        }
    }

    public void addDocument(Document doc) throws DocumentStorageException {
        documents.add(Objects.requireNonNull(doc, "Документ не может быть null"));
        save();
    }

    public void updateStatus(int index, DocumentStatus newStatus) throws DocumentStorageException {
        Document doc = getDocument(index);
        doc.setStatus(newStatus);
        save();
    }

    public Document getDocument(int index) {
        if (index < 0 || index >= documents.size()) {
            throw new IndexOutOfBoundsException(
                    "Документ с индексом " + index + " не найден (всего документов: " + documents.size() + ")");
        }
        return documents.get(index);
    }

    public List<Document> getAll() {
        return Collections.unmodifiableList(documents);
    }

    public List<Document> getSortedBySize() {
        List<Document> sorted = new ArrayList<>(documents);
        Collections.sort(sorted);
        return sorted;
    }

    public long getTotalSize() {
        long total = 0;
        for (Document doc : documents) {
            total += doc.getSizeInBytes();
        }
        return total;
    }
}
