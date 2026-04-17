public class MediaAdapter implements MediaPlayerTarget {
    private LegacyAudioPlayer player = new LegacyAudioPlayer();

    public void play(String file) {
        player.playMp3(file);
    }
}
