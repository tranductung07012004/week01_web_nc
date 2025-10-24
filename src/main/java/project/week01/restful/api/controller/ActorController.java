package project.week01.restful.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project.week01.restful.api.entity.Actor;
import project.week01.restful.api.service.ActorService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/actors")
@CrossOrigin(origins = "*")
public class ActorController {
    
    @Autowired
    private ActorService actorService;
    
    @GetMapping
    public ResponseEntity<List<Actor>> getAllActors() {
        try {
            List<Actor> actors = actorService.getAllActors();
            return ResponseEntity.ok(actors);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Actor> getActorById(@PathVariable Integer id) {
        try {
            Optional<Actor> actor = actorService.getActorById(id);
            if (actor.isPresent()) {
                return ResponseEntity.ok(actor.get());
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @PostMapping
    public ResponseEntity<Actor> createActor(@RequestBody Actor actor) {
        try {
            if (actor.getFirstName() == null || actor.getFirstName().trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            if (actor.getLastName() == null || actor.getLastName().trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            
            Actor createdActor = actorService.createActor(actor);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdActor);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Actor> updateActor(@PathVariable Integer id, @RequestBody Actor actor) {
        try {
            if (actor.getFirstName() == null || actor.getFirstName().trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            if (actor.getLastName() == null || actor.getLastName().trim().isEmpty()) {
                return ResponseEntity.badRequest().build();
            }
            
            Actor updatedActor = actorService.updateActor(id, actor);
            return ResponseEntity.ok(updatedActor);
        } catch (RuntimeException e) {
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteActor(@PathVariable Integer id) {
        try {
            boolean deleted = actorService.deleteActor(id);
            if (deleted) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
