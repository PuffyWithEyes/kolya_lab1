package com.nicko;
public class Song {
	private Integer id;
	private String title;
	private Integer lengthSeconds;

	public Song() {
	}

	public Song(String title, Integer lengthSeconds) {
		this.title = title;
		this.lengthSeconds = lengthSeconds;
	}

	// Геттеры и сеттеры
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}

	public Integer getLengthSeconds() {
		return lengthSeconds;
	}
	public void setLengthSeconds(Integer lengthSeconds) {
		this.lengthSeconds = lengthSeconds;
	}

	@Override
	public String toString() {
		return "Song{id=%d, title='%s', lengthSeconds=%d}".formatted(id, title,
				lengthSeconds);
	}
}