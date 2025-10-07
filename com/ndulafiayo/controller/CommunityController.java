package com.ndulafiayo.controller;

import com.ndulafiayo.community.Community;
//import com.ndulafiayo.community.community;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/Communities")

public class CommunityController {
    @GetMapping
    public List<Community> getallCommunities(){
        List<Community> communities = new ArrayList<>();

        communities.add(new Community("Enugu", "Enugu", "Coal City", 23, 123000));
        communities.add(new Community("Kano", "Kano", "Commerce Hub", 44, 500000));
        communities.add(new Community("Lagos", "Ikeja", "Centre of Excellence", 20, 800000));

        return communities;
    }

}
