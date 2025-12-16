package com.pluralsight.SalikaSpringBoot.data;

import com.pluralsight.SalikaSpringBoot.model.Actor;

import java.util.List;

public interface ActorDao {
    List<Actor> getAll();
    Actor add(Actor actor);
}
