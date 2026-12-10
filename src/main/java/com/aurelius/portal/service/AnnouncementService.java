package com.aurelius.portal.service;

import com.aurelius.portal.model.Announcement;
import com.aurelius.portal.repository.AnnouncementRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AnnouncementService {

    private final AnnouncementRepository announcementRepository;

    public AnnouncementService(AnnouncementRepository announcementRepository) {
        this.announcementRepository = announcementRepository;
    }

    public List<Announcement> getAllAnnouncements() {
        return announcementRepository.findAllByOrderByIdDesc();
    }

    public List<Announcement> getByCategory(String category) {
        if (category == null || category.isBlank() || "All".equalsIgnoreCase(category)) {
            return announcementRepository.findAllByOrderByIdDesc();
        }
        return announcementRepository.findByCategoryOrderByDateDesc(category);
    }

    public Optional<Announcement> getById(Long id) {
        return announcementRepository.findById(id);
    }

    public Announcement createAnnouncement(Announcement announcement) {
        if (announcement.getDate() == null || announcement.getDate().isBlank()) {
            announcement.setDate("Aug 14, 2026");
        }
        return announcementRepository.save(announcement);
    }

    public Announcement updateAnnouncement(Long id, Announcement updatedData) {
        return announcementRepository.findById(id).map(existing -> {
            existing.setTitle(updatedData.getTitle());
            existing.setPriority(updatedData.getPriority());
            existing.setCategory(updatedData.getCategory());
            existing.setAuthor(updatedData.getAuthor());
            existing.setContent(updatedData.getContent());
            return announcementRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Announcement not found with ID: " + id));
    }

    public void deleteAnnouncement(Long id) {
        announcementRepository.deleteById(id);
    }
}
