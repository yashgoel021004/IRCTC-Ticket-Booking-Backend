package org.example.Services;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import org.example.entities.Train;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class TrainServices {
    private static final String TRAIN_DB_PATH = "app/src/main/java/org/example/LocalDb/trains.json";
    private List<Train> trainList;
    private final ObjectMapper objectMapper;

    public TrainServices() throws IOException {
        objectMapper = new ObjectMapper();
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        objectMapper.setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);
        loadTrains();
    }

    private void loadTrains() throws IOException {
        trainList = objectMapper.readValue(new File(TRAIN_DB_PATH), new TypeReference<List<Train>>() {});
    }

    public List<Train> searchTrains(String source, String destination) {
        try {
            return trainList.stream().filter(train -> validTrain(train, source, destination)).collect(Collectors.toList());
        } catch (Exception e) {
            System.out.println("Error in searchTrains: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public void addTrain(Train newTrain) {
        Optional<Train> existingTrain = trainList.stream().filter(train -> train.getTrainId().equalsIgnoreCase(newTrain.getTrainId())).findFirst();
        if(existingTrain.isPresent()) {
            updateTrain(newTrain);
        }
        else {
            trainList.add(newTrain);
            saveTrainListToFile();
        }
    }

    private void saveTrainListToFile() {
        try {
            objectMapper.writeValue(new File(TRAIN_DB_PATH), trainList);
        } catch (IOException e) {
            System.out.println("Failed to save train list to file: " + e.getMessage());
        }
    }

    private void updateTrain(Train updatedTrain) {
        OptionalInt index = IntStream.range(0, trainList.size()).filter(i -> trainList.get(i).getTrainId().equalsIgnoreCase(updatedTrain.getTrainId())).findFirst();
        if(index.isPresent()) {
            trainList.set(index.getAsInt(), updatedTrain);
            saveTrainListToFile();
        }
        else {
            addTrain(updatedTrain);
        }
    }


    private boolean validTrain(Train train, String source, String destination) {

        List<String> stationOrder = train.getStations();

        int sourceIndex = -1;
        int destinationIndex = -1;

        for (int i = 0; i < stationOrder.size(); i++) {
            if (stationOrder.get(i).equalsIgnoreCase(source)) {
                sourceIndex = i;
            }
            if (stationOrder.get(i).equalsIgnoreCase(destination)) {
                destinationIndex = i;
            }
        }

        return sourceIndex != -1
                && destinationIndex != -1
                && sourceIndex < destinationIndex;
    }
}
