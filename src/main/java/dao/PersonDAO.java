package dao;

import model.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Person data access object
 */
public class PersonDAO {
    /**
     * Database connection
     */
    private final Connection conn;

    /**
     * Makes PersonDAO object
     * @param conn Connection
     */
    public PersonDAO(Connection conn) {
        this.conn = conn;
    }

    /**
     * Add person to database
     * @param person Person to add
     * @throws DataAccessException
     */
    public void createPerson(Person person) throws DataAccessException{
        // Make sql query string
        String sql = "INSERT INTO Persons (personID, associatedUsername, firstName, lastName, gender, " +
        " fatherID, motherID, spouseID) VALUES (?,?,?,?,?,?,?,?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, person.getPersonID());
            stmt.setString(2, person.getAssociatedUsername());
            stmt.setString(3, person.getFirstName());
            stmt.setString(4, person.getLastName());
            stmt.setString(5, person.getGender());
            stmt.setString(6, person.getFatherID());
            stmt.setString(7, person.getMotherID());
            stmt.setString(8, person.getSpouseID());

            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error encountered while inserting a person into the database");
        }
    }

    /**
     * Query for a person by their ID
     * @param personID PersonID to query
     * @return Person
     * @throws DataAccessException
     */
    public Person getPersonByID(String personID)throws DataAccessException{
        Person person;
        ResultSet rs;
        String sql = "SELECT * FROM Persons WHERE personID = ?;";
        try (PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, personID);
            rs = stmt.executeQuery();
            if (rs.next()) {
                person = new Person(rs.getString("personID"), rs.getString("associatedUsername"),
                        rs.getString("firstName"), rs.getString("lastName"), rs.getString("gender"),
                        rs.getString("fatherID"), rs.getString("motherID"), rs.getString("spouseID"));
                return person;
            } else {
                return null;
            }
        } catch (SQLException e){
            e.printStackTrace();
            throw new DataAccessException("Error encountered while finding a person in the database (by personID)");
        }
    }

    /**
     * Query for list of people based on associatedUsername
     * @param associatedUsername
     * @return List of people
     * @throws DataAccessException
     */
    public List<Person> getPeopleByAssociatedUsername(String associatedUsername) throws DataAccessException {
        List<Person> people = new ArrayList<>();
        ResultSet rs;
        String sql = "SELECT * FROM Persons WHERE associatedUsername = ?;";

        try (PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, associatedUsername);
            rs = stmt.executeQuery();

            if (!rs.next()){
                return null;
            }
            do {
                Person person = new Person(rs.getString("personID"), rs.getString("associatedUsername"),
                        rs.getString("firstName"), rs.getString("lastName"), rs.getString("gender"),
                        rs.getString("fatherID"), rs.getString("motherID"), rs.getString("spouseID"));

                people.add(person);
            } while (rs.next());

            return people;

        } catch (SQLException e){
            e.printStackTrace();
            throw new DataAccessException("Error encountered trying to get list of people based on associatedUsername");
        }

    }

    /**
     * Clears Person table
     * @throws DataAccessException
     */
    public void clear() throws DataAccessException{
        String sql = "DELETE FROM Persons";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Error encountered while clearing the Persons table");
        }
    }
}
