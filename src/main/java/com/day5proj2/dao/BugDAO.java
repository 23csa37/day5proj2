package com.day5proj2.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.day5proj2.models.Bug;
import com.day5proj2.util.DBUtil;

public class BugDAO {

    // INSERT
    public void insertBug(Bug bug) {

        try {

            Connection con = DBUtil.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO bugs(title, description, status) VALUES (?, ?, ?)"
            );

            ps.setString(1, bug.getTitle());
            ps.setString(2, bug.getDescription());
            ps.setString(3, bug.getStatus());

            ps.executeUpdate();

            System.out.println("Bug inserted successfully");

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // VIEW
    public List<Bug> getAllBugs() {

        List<Bug> bugs = new ArrayList<>();

        try {

            Connection con = DBUtil.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM bugs"
            );

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Bug bug = new Bug(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("status")
                );

                bugs.add(bug);
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return bugs;
    }

    // UPDATE
    public void updateBugStatus(int id, String status) {

        try {

            Connection con = DBUtil.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE bugs SET status=? WHERE id=?"
            );

            ps.setString(1, status);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Bug updated successfully");

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteBug(int id) {

        try {

            Connection con = DBUtil.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM bugs WHERE id=?"
            );

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Bug deleted successfully");

            ps.close();
            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}