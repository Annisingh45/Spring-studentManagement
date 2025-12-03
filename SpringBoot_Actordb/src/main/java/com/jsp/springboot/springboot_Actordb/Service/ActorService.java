package com.jsp.springboot.springboot_Actordb.Service;

import java.util.List;

import com.jsp.springboot.springboot_Actordb.entity.Actor;

public interface ActorService {
	public Actor addActor(Actor actor);

	public List<Actor> findAllActor();

	public Actor findActorById(int actorId);

	Actor deleteActorById(int actorId);

	public Actor updateActorById(Actor actor);

}
