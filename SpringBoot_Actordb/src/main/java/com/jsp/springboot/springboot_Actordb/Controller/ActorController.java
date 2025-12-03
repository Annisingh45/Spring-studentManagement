package com.jsp.springboot.springboot_Actordb.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.springboot.springboot_Actordb.Service.ActorService;
import com.jsp.springboot.springboot_Actordb.entity.Actor;
import com.jsp.springboot.springboot_Actordb.utility.ResponseStructure;

//@Controller
//@ResponseBody
@RestController
public class ActorController {
	
	@Autowired
	private ActorService actorService;
	//ActorService=new ActorServiceImpl();
	
	public Map<String,Object> sendresponse(int status,String message,Actor data)
	{
		return Map.of("status",status,
				     "message",message,
				     "data",data
				);
		
	}
	
	//@RequestMapping(value="/actors",method=RequestMethod.POST)
//	@PostMapping("/actors")
	//using map
//	public Map<String,Object> addActor(@RequestBody Actor actor) {
//		actor=actorService.addActor(actor);
//		return this.sendresponse(201,"Actor details inserted",actor);
		
	@PostMapping("/actors")
		public ResponseStructure<Actor>  addActor(@RequestBody Actor actor) {
			actor=actorService.addActor(actor);
			return ResponseStructure.create(HttpStatus.CREATED.value(),"Actor details inserted",actor);
	}
	
	
	
	//@RequestMapping(value="/actors",method=RequestMethod.GET)
	@GetMapping("/actors")
	
//	public List<Actor> finfAllActors(){
//		return actorService.findAllActor();
	
	public ResponseStructure<List<Actor>>  findAllActors() {
		List<Actor> actor=actorService.findAllActor();
		return ResponseStructure.create(HttpStatus.FOUND.value(),"Actor details inserted",actor);
	}
	
	
	
	//Find unique actor
	//Requirement:actorId
	//Output:Actor object
	@GetMapping("/find-actor")
//	public Actor findActorById(@RequestParam int actorId) {
//		return actorService.findActorById(actorId);
	
	public ResponseEntity<ResponseStructure<Actor>> findActorById(@RequestParam int actorId) {
		Actor actor=actorService.findActorById(actorId);
//		return ResponseStructure.create(HttpStatus.OK.value(),"Actor details inserted",actor);
		return ResponseEntity.status(HttpStatus.FOUND).body(ResponseStructure.create(HttpStatus.FOUND.value(), "User Found", actor));
	}
	
	
	
	
	// we can write this logic in applicationExceptionHandler class
	
//	@ExceptionHandler
//	public Map<String ,Object> handleUserNotFoundById(UserNotFoundByIdException ex)
//	{
//		//1st approach by using static method present in map interface
////		return Map.of("status",404,
////				     "message",  ex.getMessage(),
////				     "rootcause", "user not found by the given id"
////				);
//		
//		Map<String,Object> response=new HashMap<String, Object>();
//		response.put("status",404);
//		response.put ("message",  ex.getMessage());
//		response.put( "rootcause", "user not found by the given id");
//		return response;
//	}
	
	
	
	
	
	
	@DeleteMapping("/delete")
	public Actor deleteActorById(@RequestParam int actorId)
	{
		return actorService.deleteActorById(actorId);
	}
	
	@PutMapping("/Update-actor")
		public Actor updateActorById(@RequestBody Actor actor) {
			return actorService.updateActorById(actor);
		}
	

}
