package com.corejava.Interface.Devices;

public class SmartPhone implements Camera, MusicPlayer, phone {

    @Override
    public void takePhoto() {
        System.out.println("Take my photo");
    }

    @Override
    public void recordVideo() {
        System.out.println("Take my Video");
    }

    @Override
    public void playMusic() {
        System.out.println("please play Guru song");
    }

    @Override
    public void stopMusic() {
        System.out.println("Stop music yaar");
    }

    @Override
    public void makeCall(String number) {
        System.out.println("Make call to Ammi");
    }

    @Override
    public void endCall() {
        System.out.println("I will call you later");

    }
}
