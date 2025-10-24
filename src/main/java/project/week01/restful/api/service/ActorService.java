package project.week01.restful.api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import project.week01.restful.api.entity.Actor;
import project.week01.restful.api.repository.ActorRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ActorService {
    
    @Autowired
    private ActorRepository actorRepository;

    @PersistenceContext
    private EntityManager entityManager;
    
    public List<Actor> getAllActors() {
        return actorRepository.findAll();
    }
    
    public Optional<Actor> getActorById(Integer id) {
        return actorRepository.findById(id);
    }
    
    public Actor createActor(Actor actor) {
        if (actorRepository.existsByFirstNameAndLastName(actor.getFirstName(), actor.getLastName())) {
            throw new RuntimeException("Actor with name " + actor.getFirstName() + " " + actor.getLastName() + " already exists");
        }
        
        actor.setLastUpdate(LocalDateTime.now());
        return actorRepository.save(actor);
    }
    
    public Actor updateActor(Integer id, Actor updatedActor) {
        Optional<Actor> existingActor = actorRepository.findById(id);
        
        if (existingActor.isPresent()) {
            Actor actor = existingActor.get();
            actor.setFirstName(updatedActor.getFirstName());
            actor.setLastName(updatedActor.getLastName());
            actor.setLastUpdate(LocalDateTime.now());
            
            return actorRepository.save(actor);
        } else {
            throw new RuntimeException("Actor with ID " + id + " not found");
        }
    }

    @Transactional
    public boolean deleteActor(Integer id) {
        if (actorRepository.existsById(id)) {
            entityManager.createNativeQuery("DELETE FROM film_actor WHERE actor_id = ?")
                    .setParameter(1, id)
                    .executeUpdate();

            actorRepository.deleteById(id);
            return true;
        } else {
            throw new RuntimeException("Actor with ID " + id + " not found");
        }
    }

}
