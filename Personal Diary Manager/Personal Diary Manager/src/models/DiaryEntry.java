
package models;


public class DiaryEntry {

    private String title;
    private String path;

    public DiaryEntry(String title, String path) {
        this.title = title;
        this.path = path;
    }

    @Override
    public String toString() {
        return title;
    }
}

