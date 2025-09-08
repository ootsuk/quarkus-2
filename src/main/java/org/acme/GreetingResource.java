package org.acme;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
//import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.jboss.resteasy.reactive.RestQuery;

@Path("/hello")
public class GreetingResource {

    @GET
    @Transactional
    @Produces(MediaType.TEXT_PLAIN)
    public String hello(@RestQuery String name) {
        Greeting greeting =new Greeting();
        greeting.name =name;
        greeting.persist();
        return "Hello"+name;
    }
    @GET
    @Path("/names")
    @Produces(MediaType.TEXT_PLAIN)
    public String names(){
        List<Greeting> greetings = Greeting.listAll();
        String names = greetings.stream()
            .map(g -> g.name)
            .collect(Collectors.joining(", "));
        return "I've saido hello to"+names;
    }
}
