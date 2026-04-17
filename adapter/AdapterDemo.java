public class AdapterDemo {
    public static void main(String[] args) {
        MediaPlayerTarget modernMediaPlayer = new ModernMediaPlayer();
        modernMediaPlayer.play("video.mp4");

        MediaPlayerTarget player = new MediaAdapter();
        player.play("song.mp3");
    }
}
