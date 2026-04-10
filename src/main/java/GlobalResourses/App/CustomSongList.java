package GlobalResourses.App;

import LogicAndObjects.Objects.Songs.Songs;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.Collection;
import java.util.stream.Stream;

public class CustomSongList extends ArrayList<Songs> {

    public CustomSongList() {
    }

    public CustomSongList(Collection<Songs> songList) {
        this.addAll(songList);
    }

    public Songs getLast() {
        if (size() == 0) return null;
        return get(size() - 1);
    }

    public Songs getFirst() {
        if (size() == 0) return null;
        return this.get(0);
    }

    public Songs getByIdFirst(int songId) {
        for (Songs song : this) {
            if (song.getId() == songId) return song;
        }
        return null;
    }

    public Stream<Songs> getByIdAll(int songId) {
        return this.parallelStream().filter(song -> song.getId() == songId);
    }

    @Override
    public boolean contains(Object object) {
        if (object instanceof Songs) {
            for (Songs song : this) {
                if (object == song) return true;
                if (((Songs) object).getId() == song.getId() & ((Songs) object).getMod() == song.getMod())
                    return true;
            }
        } else return false;
        return false;
    }

    public ObservableList<Songs> getObs() {
        return FXCollections.observableArrayList(this);
    }

    public int getSongsWithSameIds(Songs checkedSong) {
        int counter = 0;
        for (Songs song : this) {
            if (song.getId() == checkedSong.getId())
                counter++;
        }
        return counter;
    }
}
