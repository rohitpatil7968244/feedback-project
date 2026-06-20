package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/feedback")
@CrossOrigin
public class FeedbackController {

    @Autowired
    private FeedbackRepository repo;

    @PostMapping

    public String saveFeedback(
            @RequestParam String name,
            @RequestParam String city,
            @RequestParam String email,
            @RequestParam int age,
            @RequestParam String feedback) {

        Feedback fb = new Feedback();
        fb.setName(name);
        fb.setCity(city);
        fb.setEmail(email);
        fb.setAge(age);
        fb.setFeedback(feedback);

        repo.save(fb);

        return "redirect:/success.html";
    }

    @GetMapping("/all")
    @ResponseBody
    public java.util.List<Feedback> getAllFeedback() {
        return repo.findAll();
    }

    @DeleteMapping("/{id}")
    @ResponseBody
    public String deleteFeedback(@PathVariable Long id) {
        repo.deleteById(id);
        return "Deleted Successfully";
    }

    @PutMapping("/{id}")
    @ResponseBody
    public String updateFeedback(@PathVariable Long id,
                                 @RequestBody Feedback updated) {

        Feedback fb = repo.findById(id).orElse(null);

        if (fb == null) {
            return "Not Found";
        }

        fb.setName(updated.getName());
        fb.setCity(updated.getCity());
        fb.setEmail(updated.getEmail());
        fb.setAge(updated.getAge());
        fb.setFeedback(updated.getFeedback());

        repo.save(fb);

        return "Updated Successfully";
    }

}