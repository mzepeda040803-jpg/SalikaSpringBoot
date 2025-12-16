package com.pluralsight.SalikaSpringBoot.data;

import com.pluralsight.SalikaSpringBoot.model.Actor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Component
//component: a spring-managed bean
@Primary
public class ActorDaoInMemory implements ActorDao{
    private List<Actor> actors;


    private int nextId = 1;

    public ActorDaoInMemory() {
        this.actors = new ArrayList<>();
    }

    @Override
    public List<Actor> getAll() {
        actors.add(new Actor(1, "Tom", "Hanks", LocalDateTime.now()));
        actors.add(new Actor(2, "Meryl", "Streep", LocalDateTime.now()));
        actors.add(new Actor(3, "Denzel", "Washington", LocalDateTime.now()));
        actors.add(new Actor(4, "Viola", "Davis", LocalDateTime.now()));
        actors.add(new Actor(5, "Leonardo", "DiCaprio", LocalDateTime.now()));
        return actors;
    }

    @Override
    public Actor add(Actor actor) {
        actor.setActorId(nextId++);
        actors.add(actor);
        return actor;
    }
}
