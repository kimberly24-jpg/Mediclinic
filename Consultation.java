/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week12;

/**
 *
 * @author mkimb
 */
public class Consultation {

    private String consultationID;
    private String consultationDate;
    private String doctorID;
    private String patientNIC;
    private String remarks;

    public Consultation(String consultationID, String consultationDate,
                        String doctorID, String patientNIC, String remarks) {
        this.consultationID = consultationID;
        this.consultationDate = consultationDate;
        this.doctorID = doctorID;
        this.patientNIC = patientNIC;
        this.remarks = remarks;
    }

    public String getConsultationID() {
        return consultationID;
    }

    public void setConsultationID(String consultationID) {
        this.consultationID = consultationID;
    }

    public String getConsultationDate() {
        return consultationDate;
    }

    public void setConsultationDate(String consultationDate) {
        this.consultationDate = consultationDate;
    }

    public String getDoctorID() {
        return doctorID;
    }

    public void setDoctorID(String doctorID) {
        this.doctorID = doctorID;
    }

    public String getPatientNIC() {
        return patientNIC;
    }

    public void setPatientNIC(String patientNIC) {
        this.patientNIC = patientNIC;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}