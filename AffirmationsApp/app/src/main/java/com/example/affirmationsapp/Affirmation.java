package com.example.affirmationsapp;

public class Affirmation {
    private int imageResourceId;
    private int stringResourceId;

    public Affirmation(int imageResourceId, int stringResourceId) {
        this.imageResourceId = imageResourceId;
        this.stringResourceId = stringResourceId;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }

    public void setImageResourceId(int imageResourceId) {
        this.imageResourceId = imageResourceId;
    }

    public int getStringResourceId() {
        return stringResourceId;
    }

    public void setStringResourceId(int stringResourceId) {
        this.stringResourceId = stringResourceId;
    }
}