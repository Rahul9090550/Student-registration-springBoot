package com.student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class C {

    @Autowired
    R r;

    // home - show add form
    @GetMapping("/")
    public String home(Model m) {
        m.addAttribute("s", new S());
        return "index";
    }

    // save new student
    @PostMapping("/add")
    public String add(@ModelAttribute S s) {
        r.save(s);
        return "redirect:/list";
    }

    // show all students
    @GetMapping("/list")
    public String list(Model m) {
        m.addAttribute("l", r.findAll());
        return "list";
    }

    // load edit form
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable int id, Model m) {
        S s = r.findById(id).orElse(null);
        m.addAttribute("s", s);
        return "edit";
    }

    // save edited student
    @PostMapping("/update")
    public String update(@ModelAttribute S s) {
        r.save(s);
        return "redirect:/list";
    }

    // delete student
    @GetMapping("/del/{id}")
    public String del(@PathVariable int id) {
        r.deleteById(id);
        return "redirect:/list";
    }
}
