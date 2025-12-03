package com.jsp.springboot.springboot_Actordb.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.springboot.springboot_Actordb.Repository.ActorRepository;
import com.jsp.springboot.springboot_Actordb.Service.ActorService;
import com.jsp.springboot.springboot_Actordb.entity.Actor;
import com.jsp.springboot.springboot_Actordb.exception.ActorNotFoundException;
import com.jsp.springboot.springboot_Actordb.exception.UserNotFoundByIdException;

@Service
public class ActorServiceimpl implements ActorService {
	@Autowired
	private ActorRepository actorRepository;

	@Override
	public Actor addActor(Actor actor) {
		return actorRepository.save(actor);
	}

	@Override
	public List<Actor> findAllActor() {
		List<Actor> actors = actorRepository.findAll();
		if (actors.isEmpty()) {
			throw new  ActorNotFoundException("Failed to find the actor ");
		} else {
			return actors;
		}

	}

	@Override
	public Actor findActorById(int actorId) {
		// System.out.println("Finding actor by Id: "+ actorId);
		// return actorRepository.findById(actorId).orElseThrow();

		// Using functional programming
		return actorRepository.findById(actorId).orElseThrow(() -> new UserNotFoundByIdException("Failed to find the actor with this Id"));

		// using Optional class way
		/*
		 * Optional<Actor> optional=actorRepository.findById(actorId);
		 * if(optional.isPresent()) { Actor actor=optional.get(); return actor; } else {
		 * throw new RuntimeException("Failed to find user"); }
		 */

	}

	@Override
	public Actor deleteActorById(int actorId) {
		// using lambda
		// actorRepository.findById(actorId).ifPresentOrElse(actor->
		// actorRepository.delete(actor),()->{ throw new RuntimeException("Failed to
		// delete user")});
		Optional<Actor> optional = actorRepository.findById(actorId);
		if (optional.isPresent()) {
			Actor actor = optional.get();
			actorRepository.delete(actor);
			return actor;
		} else {
			throw new UserNotFoundByIdException("Failed to delete user");
		}

	}

	@Override
	public Actor updateActorById(Actor actor) {
		Optional<Actor> optional =actorRepository.findById(actor.getActorId());
		if(optional .isPresent())
		{
			Actor exActor=optional.get();
			exActor.setActorName(actor.getActorName());
			exActor.setActorAge(actor.getActorAge());
			exActor.setIndustry(actor.getNationality());
			exActor.setNationality(actor.getNationality());
			
			return actorRepository.save(exActor);
			
		}
		else 
		throw new UserNotFoundByIdException("Failed to update Actor");
		
	}

}
