package com.example.secondaplication;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CameraDao {

    @Insert
    long insert(Camera camera);

    @Query("SELECT * FROM camere")
    List<Camera> getAll();

    @Query("SELECT * FROM camere WHERE mp2 >= :minMp2")
    List<Camera> getCamereCuSuprafataMinima(float minMp2);

    @Query("SELECT * FROM camere WHERE id = :id")
    Camera getById(long id);

    @Update
    void update(Camera camera);

    @Delete
    void delete(Camera camera);

    @Query("DELETE FROM camere")
    void deleteAll();
}
