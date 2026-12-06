package LLD.bookmyshow;

import java.util.ArrayList;
import java.util.List;

public class CinemaCatalog {
     List<Cinema> cinemaList = new ArrayList<>();

     synchronized  void addCinema(Cinema cinema)
     {
         cinemaList.add(cinema);
     }

     synchronized void removeCinema(Cinema cinema)
     {
         cinemaList.remove(cinema);
     }

     synchronized List<Show> searchShow(String city, String cinemaName)
     {
         List<Show> result = new ArrayList<>();
         for(Cinema c: cinemaList)
         {
             if(c.city.equals(city) && c.name.equals(cinemaName))
             {
                 result.addAll(c.showList);
             }
         }
         return result;
     }

}
