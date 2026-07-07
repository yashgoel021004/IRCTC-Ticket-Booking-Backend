package org.example.Services;


import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.example.entities.Ticket;
import org.example.entities.Train;
import org.example.entities.User;
import org.example.util.UserServiceUtil;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class UserBookingService {

    private User user;
    private List<User> userList;
    private final ObjectMapper objectMapper;
    private static final String USERS_PATH = "app/src/main/java/org/example/LocalDb/users.json";

    public UserBookingService() throws IOException{
        objectMapper = new ObjectMapper();
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        objectMapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        loadUsers();
    }

    public void loadUsers() throws IOException {
        File users = new File(USERS_PATH);
        userList = objectMapper.readValue(users, new TypeReference<List<User>>() {});
    }


    public Boolean signUp(User user)  {
        try {
            Optional<User> founduser = userList.stream().filter(user1 -> {return user1.getUsername().equals(user.getUsername());}).findFirst();

            if (founduser.isPresent()) {
                System.out.println("Username already taken!");
                return false;
            }
            userList.add(user);
            saveUserListToFile();
        }catch (IOException ex) {
            System.out.println("Saving user list to file failed:  " + ex.getMessage());
            return false;
        }
        return true;
    }

    private void saveUserListToFile() throws IOException {
        File usersFile = new File(USERS_PATH);
        objectMapper.writeValue(usersFile, userList);
    }

    public void fetchBooking() {

        System.out.println("Wait! Fetching Bookings");
        user.printTickets();
    }

    public Boolean cancelBooking(String ticketId) throws IOException{
        if(user == null){
            System.out.println("Please login first.");
            return false;
        }
        if (ticketId == null || ticketId.isEmpty()) {
            System.out.println("Ticket Id cannot be null or empty");
            return Boolean.FALSE;
        }
        boolean isRemoved = user.getTicketsBooked().removeIf(ticket -> ticket.getTicketId().equals(ticketId));
        if (isRemoved) {
            saveUserListToFile();
            System.out.println("Ticket with ID " + ticketId + "has been cancelled");
            return true;
        }
        else {
            System.out.println("No ticket found with ID: " + ticketId);
            return false;
        }
    }

    public List<Train> getTrains(String source, String destination) {
        try {
            TrainServices trainService = new TrainServices();
            return trainService.searchTrains(source, destination);
        } catch (IOException ex) {
            System.out.println("Something is wrong happening!...");
            return Collections.emptyList();
        }

    }

    public Optional<User> getUserByUsername(String username) {
        return userList.stream().filter(user -> user.getUsername().equals(username)).findFirst();
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<List<Integer>> fetchSeats(Train train) {
        return train.getSeats();
    }

    public Boolean bookTrainSeat(Train train, int row, int col) {
        if (user == null) {
            System.out.println("Please login first.");
            return false;
        }
        try {
            TrainServices trainServices = new TrainServices();
            List<List<Integer>> seats = train.getSeats();
            if (row >= 0 && row < seats.size() && col >= 0 && col < seats.get(row).size()) {
                if (seats.get(row).get(col) == 0) {
                    seats.get(row).set(col, 1);
                    train.setSeats(seats);
                    trainServices.addTrain(train);
                    Ticket ticket = new Ticket();
                    ticket.setSource(train.getStations().getFirst());
                    ticket.setDestination(train.getStations().getLast());
                    ticket.setTrain(train);
                    ticket.setUserId(user.getUserId());
                    ticket.setDateOfTravel("2026-07-12");
                    ticket.setTicketId(UserServiceUtil.generateTicketId());

                    user.getTicketsBooked().add(ticket);
                    System.out.println("Seat booked successfully. Enjoy your journey");
                    System.out.println(ticket.getTicketInfo());
                    saveUserListToFile();
                    return true;
                }
                else {
                    return false;
                }
            } else {
                return false;
            }
        } catch (IOException e) {
            System.out.println("Something is wrong: " + e.getMessage());
            return Boolean.FALSE;
        }
    }

    public boolean isLoggedIn() {
        return user != null;
    }

    public void logout() {
        if(user == null){
            System.out.println("No user is currently logged in.");
        }
        else {
            System.out.println("BYE... BYE, " + user.getUsername() + "...");
            user = null;
        }
    }

    public String getCurrentUsername() {
        return user == null ? "Guest" : user.getUsername();
    }
}
