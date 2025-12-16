package com.pluralsight.SalikaSpringBoot.ui;

import com.pluralsight.SalikaSpringBoot.data.ActorDao;
import com.pluralsight.SalikaSpringBoot.model.Actor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class UserInterface implements CommandLineRunner {
    @Autowired
    private ActorDao actorDao;




    @Override
    public void run(String... args) throws Exception {
        System.out.println("Running User Interface");
        List<Actor> actors = actorDao.getAll();
        for (Actor actor: actors) {
            System.out.println(actor);
        }

    }
}
