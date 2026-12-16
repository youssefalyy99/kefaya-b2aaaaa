/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalproject;

import java.util.List;
import java.util.Optional;

/**
 *
 * @author Mega Store
 */
public interface Repository<T> {
    void save(T item);
    
    Optional<T> findById(String id);//estakhdemt Optional 3shan 22dar ageb wahed basss w 22dar ahot ay haga yaany ahot doctor ahot patient ahot ay haga 
    
    List<T> findAll();// hena ana bageb kol haga 
    
    void delete(String id);
}
