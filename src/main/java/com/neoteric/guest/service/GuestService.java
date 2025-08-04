package com.neoteric.guest.service;

import com.neoteric.guest.entity.GuestEntity;
import com.neoteric.guest.modal.GuestDto;
import com.neoteric.guest.repository.GuestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GuestService {
    private final GuestRepository guestRepository;
    public GuestService(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    public String saveGuest(GuestDto guestDto) {
        if (guestRepository.existsByName(guestDto.getName())) {
            return "Guest with this name already exists";
        }
        GuestEntity guestEntity = new GuestEntity();
        guestEntity.setName(guestDto.getName());
        guestEntity.setContactNumber(guestDto.getContactNumber());
        guestEntity.setEmail(guestDto.getEmail());
        guestRepository.save(guestEntity);
        return "Guest saved successfully";
    }

    public GuestDto getGuestByName(String name) {
        GuestEntity guestEntity = guestRepository.findByName(name);
        if (guestEntity == null) {
            return null; // or throw an exception
        }
        return new GuestDto(
                guestEntity.getName(),
                guestEntity.getContactNumber(),
                guestEntity.getEmail()
        );
    }


    public List<GuestDto> getAllGuests() {
        return guestRepository.findAll().stream()
                .map(guest -> new GuestDto(
                        guest.getName(),
                        guest.getContactNumber(),
                        guest.getEmail()
                ))
                .toList();
    }


}
