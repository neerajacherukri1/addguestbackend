package com.neoteric.guest.controller;

import com.neoteric.guest.modal.GuestDto;
import com.neoteric.guest.service.GuestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guest")
@CrossOrigin("*")
public class GuestController {
    @Autowired
    private GuestService guestService;

    @PostMapping("/addGuest")
    public String addGuest(@RequestBody GuestDto guestDto) {
        return guestService.saveGuest(guestDto);
    }

    @GetMapping("/getGuestByName/{name}")
    public GuestDto getGuestByName(@PathVariable String name) {
        return guestService.getGuestByName(name);
    }

    @GetMapping("/getAllGuests/all")
    public List<GuestDto> getAllGuests() {
        return guestService.getAllGuests();
    }
}