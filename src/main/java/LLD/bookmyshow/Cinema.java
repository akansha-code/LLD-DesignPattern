package LLD.bookmyshow;

import java.util.ArrayList;
import java.util.List;

public class Cinema {
    final String name;
    final String city;
    List<Screen> screenList =  new ArrayList<>();
    List<Show> showList =  new ArrayList<>();

    public Cinema(String name, String city) {
        this.name = name;
        this.city = city;
    }
}
