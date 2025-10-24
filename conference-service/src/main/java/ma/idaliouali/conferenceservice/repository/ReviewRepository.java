package ma.idaliouali.conferenceservice.repository;

import ma.idaliouali.conferenceservice.dto.ReviewDTO;
import ma.idaliouali.conferenceservice.entity.Conference;
import ma.idaliouali.conferenceservice.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findReviewsByConferenceId(Long conferenceId);

}