package web.services;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CarServiceImp implements CarService {
    private final List<Car> carList;

    public CarServiceImp() {
        carList = new ArrayList<>();
        carList.add(new Car("Ford", 1995, "Синий"));
        carList.add(new Car("Volvo", 2013, "Серый"));
        carList.add(new Car("Opel", 2017, "Белый"));
        carList.add(new Car("Audi", 2024, "Черынй"));
        carList.add(new Car("Tesla", 2025, "Красный"));
    }

    @Override
    public List<Car> getCars(Integer count) {
        if (count == null || count < 0 || count >= carList.size()) {
            return carList;
        }
        return carList.stream().limit(count).collect(Collectors.toList());
    }
}
