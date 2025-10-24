package ma.idaliouali.keynoteservice.repository;

import ma.idaliouali.keynoteservice.entity.Keynote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;


@RepositoryRestResource
public interface KeynoteRepository extends JpaRepository<Keynote, Long> {
}
