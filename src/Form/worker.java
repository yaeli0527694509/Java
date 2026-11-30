package Form;

import javax.swing.*;
import java.util.ArrayList;

public class worker {
    private JTextField id;
    private JTextField first_name;
    private JTextField last_name;
    private JSpinner salary;
    private JComboBox specialty;
    private JCheckBox academin_education;
    private JTextField elemntry_dchool;
    private JTextField high_school;
    private JButton menu;
    private JButton save;

    ArrayList<worker> array = new ArrayList<>();

    Void addWorker(worker w){
        array.add(w);
        return null;
    }

    public worker(JTextField id, JTextField first_name, JTextField last_name, JSpinner salary, JComboBox specialty, JCheckBox academin_education, JTextField elemntry_dchool, JTextField high_school) {
        this.id = id;
        this.first_name = first_name;
        this.last_name = last_name;
        this.salary = salary;
        this.specialty = specialty;
        this.academin_education = academin_education;
        this.elemntry_dchool = elemntry_dchool;
        this.high_school = high_school;
    }

    public worker() {
    }

    public JTextField getId() {
        return id;
    }

    public void setId(JTextField id) {
        this.id = id;
    }

    public JTextField getFirst_name() {
        return first_name;
    }

    public void setFirst_name(JTextField first_name) {
        this.first_name = first_name;
    }

    public JTextField getLast_name() {
        return last_name;
    }

    public void setLast_name(JTextField last_name) {
        this.last_name = last_name;
    }

    public JSpinner getSalary() {
        return salary;
    }

    public void setSalary(JSpinner salary) {
        this.salary = salary;
    }

    public JComboBox getSpecialty() {
        return specialty;
    }

    public void setSpecialty(JComboBox specialty) {
        this.specialty = specialty;
    }

    public JCheckBox getAcademin_education() {
        return academin_education;
    }

    public void setAcademin_education(JCheckBox academin_education) {
        this.academin_education = academin_education;
    }

    public JTextField getElemntry_dchool() {
        return elemntry_dchool;
    }

    public void setElemntry_dchool(JTextField elemntry_dchool) {
        this.elemntry_dchool = elemntry_dchool;
    }

    public JTextField getHigh_school() {
        return high_school;
    }

    public void setHigh_school(JTextField high_school) {
        this.high_school = high_school;
    }

    public JButton getMenu() {
        return menu;
    }

    public void setMenu(JButton menu) {
        this.menu = menu;
    }

    public JButton getSave() {
        return save;
    }

    public void setSave(JButton save) {
        this.save = save;
    }
}
