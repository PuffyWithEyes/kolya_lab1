package com.nicko;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.zaxxer.hikari.HikariDataSource;

public class SongRepository {
	private final HikariDataSource dataSource;

	public SongRepository(HikariDataSource dataSource) {
		this.dataSource = dataSource;
	}

	public int save(Song song) {
        String sql = "INSERT INTO schema_14.song (title, length_seconds) VALUES (?, ?) RETURNING id";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, song.getTitle());
            pstmt.setInt(2, song.getLengthSeconds());
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }
            throw new SQLException("Не удалось получить ID сохраненной записи");
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при сохранении Song", e);
        }
    }
	public Optional<Song> findById(int id) {
        String sql = "SELECT * FROM schema_14.song WHERE id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return Optional.of(mapResultSetToSong(rs));
            }
            return Optional.empty();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске Song по ID", e);
        }
    }
	public List<Song> findAll() {
        String sql = "SELECT * FROM schema_14.song";
        List<Song> songs = new ArrayList<>();

        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                songs.add(mapResultSetToSong(rs));
            }
            return songs;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении всех Song", e);
        }
    }
	public boolean update(Song song) {
        String sql = "UPDATE schema_14.song SET title = ?, length_seconds = ? WHERE id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, song.getTitle());
            pstmt.setInt(2, song.getLengthSeconds());
            pstmt.setInt(3, song.getId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении Song", e);
        }
    }
	public void deleteById(int id) {
        String sql = "DELETE FROM schema_14.song WHERE id = ?";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении Song", e);
        }
    }
	private Song mapResultSetToSong(ResultSet rs) throws SQLException {
		Song song = new Song();
		song.setId(rs.getInt("id"));
		song.setTitle(rs.getString("title"));
		song.setLengthSeconds(rs.getInt("length_seconds"));
		return song;
	}
}
