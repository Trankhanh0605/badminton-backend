package com.pl.p3;

import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

/**
 * Business logic for managing badminton player rankings.
 */
@Service
public class BadmintonPlayerService {

    private final BadmintonPlayerRepository repository;

    public BadmintonPlayerService(BadmintonPlayerRepository repository) {
        this.repository = repository;
    }

    public List<BadmintonPlayer> findAll(String nationality, Integer limit) {
        if (limit != null && limit < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "limit must be at least 1");
        }
        String trimmedNationality = nationality != null && !nationality.isBlank() ? nationality.trim() : null;
        if (limit != null) {
            Pageable pageable = PageRequest.of(0, limit);
            return trimmedNationality != null
                    ? repository.findByNationalityIgnoreCaseOrderByRankAsc(trimmedNationality, pageable)
                    : repository.findAllByOrderByRankAsc(pageable);
        }
        return trimmedNationality != null
                ? repository.findByNationalityIgnoreCaseOrderByRankAsc(trimmedNationality)
                : repository.findAllByOrderByRankAsc();
    }

    public BadmintonPlayer findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Badminton player not found with id: " + id
                ));
    }

    public BadmintonPlayer create(BadmintonPlayerRequest request) {
        BadmintonPlayer player = new BadmintonPlayer(
                request.rank(),
                request.points(),
                request.tournaments(),
                request.name().trim(),
                request.nationality().trim()
        );
        return repository.save(player);
    }

    public BadmintonPlayer update(Long id, BadmintonPlayerRequest request) {
        BadmintonPlayer player = findById(id);
        player.setRank(request.rank());
        player.setPoints(request.points());
        player.setTournaments(request.tournaments());
        player.setName(request.name().trim());
        player.setNationality(request.nationality().trim());
        return repository.save(player);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Badminton player not found with id: " + id
            );
        }
        repository.deleteById(id);
    }
}
