package repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {
    public static void initialize() {
        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement()) {

            // 예시: 영상 관리 테이블 생성
            String createVideosTable = """
                CREATE TABLE IF NOT EXISTS videos (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    title TEXT NOT NULL,
                    path TEXT NOT NULL,
                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                );
            """;

            // 예시: 태그 테이블 생성
            String createTagsTable = """
                CREATE TABLE IF NOT EXISTS tags (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT UNIQUE NOT NULL
                );
            """;

            // 예시: 영상-태그 매핑 테이블 생성
            String createVideoTagsTable = """
                CREATE TABLE IF NOT EXISTS video_tags (
                    video_id INTEGER NOT NULL,
                    tag_id INTEGER NOT NULL,
                    FOREIGN KEY(video_id) REFERENCES videos(id),
                    FOREIGN KEY(tag_id) REFERENCES tags(id),
                    PRIMARY KEY(video_id, tag_id)
                );
            """;

            stmt.execute(createVideosTable);
            stmt.execute(createTagsTable);
            stmt.execute(createVideoTagsTable);

        } catch (SQLException e ) {
            throw new RuntimeException("[ERROR] DB Initializer: SQLException", e);
        } catch (Exception e ) {
            throw new RuntimeException("[ERROR] DB Initializer: Unknown Error", e);
        }
    }
}
