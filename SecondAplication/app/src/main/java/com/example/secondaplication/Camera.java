package com.example.secondaplication;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "camere")
public class Camera implements Parcelable {

    @PrimaryKey(autoGenerate = true)
    private long id;
    private float mp2;
    private boolean balcon;
    private boolean aerconditionat;
    private String incalzire;

    public Camera() {
    }

    @Ignore
    public Camera(float mp2, boolean balcon, boolean aerconditionat, String incalzire) {
        this.mp2 = mp2;
        this.balcon = balcon;
        this.aerconditionat = aerconditionat;
        this.incalzire = incalzire;
    }

    public Camera(long id, float mp2, boolean balcon, boolean aerconditionat, String incalzire) {
        this.id = id;
        this.mp2 = mp2;
        this.balcon = balcon;
        this.aerconditionat = aerconditionat;
        this.incalzire = incalzire;
    }

    protected Camera(Parcel in) {
        id = in.readLong();
        mp2 = in.readFloat();
        balcon = in.readByte() != 0;
        aerconditionat = in.readByte() != 0;
        incalzire = in.readString();
    }

    @Override
    public void writeToParcel(Parcel destination, int flags) {
        destination.writeLong(id);
        destination.writeFloat(mp2);
        destination.writeByte((byte) (balcon ? 1 : 0));
        destination.writeByte((byte) (aerconditionat ? 1 : 0));
        destination.writeString(incalzire);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Camera> CREATOR = new Creator<Camera>() {
        @Override
        public Camera createFromParcel(Parcel in) {
            return new Camera(in);
        }

        @Override
        public Camera[] newArray(int size) {
            return new Camera[size];
        }
    };

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public float getMp2() {
        return mp2;
    }

    public void setMp2(float mp2) {
        this.mp2 = mp2;
    }

    public boolean getBalcon() {
        return balcon;
    }

    public void setBalcon(boolean balcon) {
        this.balcon = balcon;
    }

    public boolean getAerconditionat() {
        return aerconditionat;
    }

    public void setAerconditionat(boolean aerconditionat) {
        this.aerconditionat = aerconditionat;
    }

    public boolean getAerConditionat() {
        return aerconditionat;
    }

    public void setAerConditionat(boolean aerconditionat) {
        this.aerconditionat = aerconditionat;
    }

    public String getIncalzire() {
        return incalzire;
    }

    public void setIncalzire(String incalzire) {
        this.incalzire = incalzire;
    }

    @Override
    public String toString() {
        return "Camera are: " + mp2 + " mp2, Balcon: " + (balcon ? "Da" : "Nu") + " Aer Conditionat: " + (aerconditionat ? "Da" : "Nu") + " Incalzire: " + incalzire;
    }
}
