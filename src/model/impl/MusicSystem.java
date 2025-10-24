package model.impl;


import model.IDevice;

public class MusicSystem implements IDevice {
    private boolean isPlaying = false;

    @Override
    public void operate() {
        isPlaying = !isPlaying;
        System.out.println("Music " + (isPlaying ? "started playing!" : "stopped."));
    }

    @Override
    public String getName() {
        return "Music System";
    }

    public boolean isPlaying() {
        return isPlaying;
    }

    public void setPlaying(boolean playing) {
        isPlaying = playing;
    }
}
