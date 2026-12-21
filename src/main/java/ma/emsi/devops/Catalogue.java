package ma.emsi.devops;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public final class Catalogue {
    private Catalogue() {
    }

    public static boolean containsTitle(Connection database, String title) throws SQLException {
        String sql = "SELECT 1 FROM books WHERE title = ?";
        try (PreparedStatement query = database.prepareStatement(sql)) {
            query.setString(1, title);
            try (var result = query.executeQuery()) {
                return result.next();
            }
        }
    }

    public static String renderTitle(String title) {
        return "<p>" + title.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;") + "</p>";
    }

    public static int decorativeIndex() {
        return (int) (Math.random() * 10);
    }

    public static String category(int priority) {
        if (priority == 1) {
            return "prioritaire";
        } else if (priority == 1) {
            return "à relire";
        }
        return "standard";
    }
}
