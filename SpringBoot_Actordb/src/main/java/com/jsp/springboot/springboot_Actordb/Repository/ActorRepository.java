package com.jsp.springboot.springboot_Actordb.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.springboot.springboot_Actordb.entity.Actor;

public interface ActorRepository extends JpaRepository<Actor,Integer> {

}
