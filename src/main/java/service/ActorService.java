package service;

import java.util.List;

import dto.ActorDTO;
import entity.Actor;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.NotFoundException;
import mapper.ActorMapper;

@ApplicationScoped
public class ActorService {

    @Inject
    ActorMapper actorMapper;

    // Get All Actors
    public List<ActorDTO> getAllActorsDTO() {
        List<Actor> actors = Actor.listAll();
        // Return DTO
        return actors.stream()
                .map(actorMapper::toDTO)
                .toList();
    }

    // Get Actor by ID
    public ActorDTO getActorById(Long actor_id) {
        Actor actor = Actor.findById(actor_id);

        if (actor == null) {
            throw new NotFoundException("actor with ID: " + actor_id + " is not found!");
        }
        return actorMapper.toDTO(actor);
    }

    // Add New Entity (Actor)
    @Transactional
    public ActorDTO adaNewActor(@Valid ActorDTO actorDTO) {
        Actor actor = actorMapper.toEntity(actorDTO);
        actor.persist();
        return actorMapper.toDTO(actor);
    }

    // Update Entity (Actor)
    @Transactional
    public ActorDTO updateActor(Long actor_id, @Valid ActorDTO updatedActorDTO) {
        Actor actor = Actor.findById(actor_id);
        // null checking
        if (actor == null) {
            throw new NotFoundException("Actor with ID: " + actor_id + " is not found!");
        }
        actorMapper.updateEntity(actor, updatedActorDTO);
        return actorMapper.toDTO(actor);
    }

    // Delete Entity (Actor)
    @Transactional
    public void deleteActor(Long actor_id) {
        Actor actor = Actor.findById(actor_id);
        // null checking
        if (actor == null) {
            throw new NotFoundException("Actor with ID:" + actor_id + " is not found!");
        }
        actor.delete();
    }
}
