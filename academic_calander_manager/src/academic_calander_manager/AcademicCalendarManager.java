package academic_calander_manager;
import java.sql.*;
import java.util.*;

public class AcademicCalendarManager {
    static final String URL = "jdbc:mysql://localhost:3306/academic_calendar";
    static final String USER = "root";   
    static final String PASS = "sowmigha";       

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Academic Calendar Manager =====");
            System.out.println("1. Add Event");
            System.out.println("2. View All Events");
            System.out.println("3. View Events by Month");
            System.out.println("4. Update Event");
            System.out.println("5. Delete Event");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addEvent(sc);
                    break;
                case 2:
                    viewAllEvents();
                    break;
                case 3:
                    viewByMonth(sc);
                    break;
                case 4:
                    updateEvent(sc);
                    break;
                case 5:
                    deleteEvent(sc);
                    break;
                case 6:
                    System.out.println("Exiting program... 👋");
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // --- ADD EVENT ---
    static void addEvent(Scanner sc) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.print("Enter Event Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Event Date (YYYY-MM-DD): ");
            String date = sc.nextLine();
            System.out.print("Enter Month Name: ");
            String month = sc.nextLine();
            System.out.print("Enter Description: ");
            String desc = sc.nextLine();

            String sql = "INSERT INTO events (event_name, event_date, month_name, description) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, date);
            ps.setString(3, month);
            ps.setString(4, desc);
            ps.executeUpdate();

            System.out.println("✅ Event added successfully!");
        } catch (Exception e) {
            System.out.println("❌ Error adding event: " + e.getMessage());
        }
    }

    // --- VIEW ALL EVENTS ---
    static void viewAllEvents() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            String sql = "SELECT * FROM events ORDER BY event_date";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n--- All Academic Events ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Event: " + rs.getString("event_name"));
                System.out.println("Date: " + rs.getDate("event_date"));
                System.out.println("Month: " + rs.getString("month_name"));
                System.out.println("Description: " + rs.getString("description"));
                System.out.println("-----------------------------------");
            }
        } catch (Exception e) {
            System.out.println("❌ Error retrieving events: " + e.getMessage());
        }
    }

    // --- VIEW BY MONTH ---
    static void viewByMonth(Scanner sc) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.print("Enter Month Name to View Events: ");
            String month = sc.nextLine();

            String sql = "SELECT * FROM events WHERE month_name = ? ORDER BY event_date";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, month);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Events in " + month + " ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Event: " + rs.getString("event_name"));
                System.out.println("Date: " + rs.getDate("event_date"));
                System.out.println("Description: " + rs.getString("description"));
                System.out.println("-----------------------------------");
            }
        } catch (Exception e) {
            System.out.println("❌ Error viewing month: " + e.getMessage());
        }
    }

    // --- UPDATE EVENT ---
    static void updateEvent(Scanner sc) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.print("Enter Event ID to Update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Event Name: ");
            String name = sc.nextLine();
            System.out.print("Enter New Date (YYYY-MM-DD): ");
            String date = sc.nextLine();
            System.out.print("Enter New Month: ");
            String month = sc.nextLine();
            System.out.print("Enter New Description: ");
            String desc = sc.nextLine();

            String sql = "UPDATE events SET event_name=?, event_date=?, month_name=?, description=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, date);
            ps.setString(3, month);
            ps.setString(4, desc);
            ps.setInt(5, id);
            ps.executeUpdate();

            System.out.println("✅ Event updated successfully!");
        } catch (Exception e) {
            System.out.println("❌ Error updating event: " + e.getMessage());
        }
    }

    // --- DELETE EVENT ---
    static void deleteEvent(Scanner sc) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.print("Enter Event ID to Delete: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM events WHERE id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("🗑 Event deleted successfully!");
        } catch (Exception e) {
            System.out.println("❌ Error deleting event: " + e.getMessage());
        }
    }
}

