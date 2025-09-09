package assignment;

import java.util.*;

// ---------------- Job Class ----------------
class Job {
    private String jobId;
    private String title;
    private String dept;
    private String location;
    private String status;

    public Job(String jobId, String title, String dept, String location, String status) {
        this.jobId = jobId;
        this.title = title;
        this.dept = dept;
        this.location = location;
        this.status = status;
    }

    public String getJobId() { return jobId; }
    public String getTitle() { return title; }
    public String getDept() { return dept; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        return "[Job] ID: " + jobId + ", Title: " + title + ", Dept: " + dept + 
               ", Location: " + location + ", Status: " + status;
    }
}

// ---------------- Applicant Class ----------------
class Applicant {
    protected String appId;
    protected String name;
    protected String email;
    protected int experience;
    protected List<String> skills;

    public Applicant(String appId, String name, String email, int experience, List<String> skills) {
        this.appId = appId;
        this.name = name;
        this.email = email;
        this.experience = experience;
        this.skills = skills;
    }

    public String getAppId() { return appId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public int getExperience() { return experience; }
    public List<String> getSkills() { return skills; }

    public double evaluate() {
        return experience * 10; // base scoring
    }

    @Override
    public String toString() {
        return "[Applicant] ID: " + appId + ", Name: " + name + ", Email: " + email +
               ", Exp: " + experience + ", Skills: " + skills;
    }
}

// ---------------- Specialized Applicants ----------------
class TechApplicant extends Applicant {
    public TechApplicant(String appId, String name, String email, int experience, List<String> skills) {
        super(appId, name, email, experience, skills);
    }

    @Override
    public double evaluate() {
        return super.evaluate() + (skills.size() * 5);
    }
}

class NonTechApplicant extends Applicant {
    public NonTechApplicant(String appId, String name, String email, int experience, List<String> skills) {
        super(appId, name, email, experience, skills);
    }

    @Override
    public double evaluate() {
        return super.evaluate() + (experience * 2);
    }
}

// ---------------- Application Class ----------------
class Application {
    private Applicant applicant;
    private Job job;
    private String stage;
    private double score;
    private String remarks;

    public Application(Applicant applicant, Job job) {
        this.applicant = applicant;
        this.job = job;
        this.stage = "Applied";
        this.score = applicant.evaluate();
        this.remarks = "Initial application received.";
    }

    public void advanceStage() {
        switch (stage) {
            case "Applied": stage = "Screening"; break;
            case "Screening": stage = "Interview"; break;
            case "Interview": stage = "Offer"; break;
        }
    }

    public Applicant getApplicant() { return applicant; }
    public Job getJob() { return job; }
    public double getScore() { return score; }
    public String getStage() { return stage; }

    @Override
    public String toString() {
        return "[Application] Applicant: " + applicant.getName() + ", Job: " + job.getTitle() +
               ", Stage: " + stage + ", Score: " + score + ", Remarks: " + remarks;
    }
}

// ---------------- ATS Service ----------------
class ATSService {
    private List<Job> jobs = new ArrayList<>();
    private List<Applicant> applicants = new ArrayList<>();
    private List<Application> applications = new ArrayList<>();

    public void addJob(Job job) { jobs.add(job); }
    public void addApplicant(Applicant applicant) { applicants.add(applicant); }

    public void apply(String appId, String jobId) {
        Applicant a = findApplicant(appId);
        Job j = findJob(jobId);
        if (a != null && j != null) {
            applications.add(new Application(a, j));
        }
    }

    public void showJobs() {
        System.out.println("\n--- All Jobs ---");
        for (Job j : jobs) System.out.println(j);
    }

    public void showApplicants() {
        System.out.println("\n--- All Applicants ---");
        for (Applicant a : applicants) System.out.println(a);
    }

    public void showApplications(String title) {
        System.out.println("\n--- Applications (" + title + ") ---");
        for (Application a : applications) System.out.println(a);
    }

    public void advanceStages() {
        System.out.println("\n--- Advancing Stages ---");
        for (Application app : applications) {
            app.advanceStage();
            System.out.println(app);
        }
    }

    public void searchApplicantsBySkill(String skill) {
        System.out.println("\n--- Search Applicants by Skill '" + skill + "' ---");
        for (Applicant a : applicants) {
            if (a.getSkills().contains(skill)) {
                System.out.println(a);
            }
        }
    }

    public void searchApplicantsByExperience(int minExp) {
        System.out.println("\n--- Search Applicants by Experience >= " + minExp + " ---");
        for (Applicant a : applicants) {
            if (a.getExperience() >= minExp) {
                System.out.println(a);
            }
        }
    }

    public void rankByScore() {
        System.out.println("\n--- Top Candidates (Ranked) ---");
        applications.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));
        for (Application app : applications) {
            System.out.println(app);
        }
    }

    private Applicant findApplicant(String appId) {
        for (Applicant a : applicants) if (a.getAppId().equals(appId)) return a;
        return null;
    }

    private Job findJob(String jobId) {
        for (Job j : jobs) if (j.getJobId().equals(jobId)) return j;
        return null;
    }
}

// ---------------- Main Class ----------------
public class ATSAppMain {
    public static void main(String[] args) {
        ATSService ats = new ATSService();

        // Add Jobs
        ats.addJob(new Job("J001", "Software Engineer", "IT", "Bangalore", "Open"));
        ats.addJob(new Job("J002", "Marketing Manager", "Marketing", "Mumbai", "Open"));
        ats.addJob(new Job("J003", "Data Analyst", "IT", "Hyderabad", "Open"));
        ats.addJob(new Job("J004", "HR Executive", "HR", "Delhi", "Open"));
        ats.addJob(new Job("J005", "Sales Executive", "Sales", "Chennai", "Open"));

        // Add Applicants
        ats.addApplicant(new TechApplicant("A001", "Jaya", "jaya@mail.com", 4, Arrays.asList("Java", "Spring")));
        ats.addApplicant(new TechApplicant("A002", "Sree", "sree@mail.com", 5, Arrays.asList("Python", "Django")));
        ats.addApplicant(new NonTechApplicant("A003", "Kumar", "kumar@mail.com", 3, Arrays.asList("Communication", "Recruitment")));
        ats.addApplicant(new TechApplicant("A004", "Anu", "anu@mail.com", 2, Arrays.asList("SQL", "Excel")));
        ats.addApplicant(new NonTechApplicant("A005", "Srinithi", "srinithi@mail.com", 6, Arrays.asList("Leadership", "Negotiation")));

        // Show Jobs & Applicants
        ats.showJobs();
        ats.showApplicants();

        // Applications
        ats.apply("A001", "J001");
        ats.apply("A003", "J002");
        ats.apply("A004", "J003");
        ats.apply("A005", "J004");

        ats.showApplications("Initial");

        // Advance Stages
        ats.advanceStages();

        // Search Applicants
        ats.searchApplicantsBySkill("Java");
        ats.searchApplicantsByExperience(4);

        // Rank Candidates
        ats.rankByScore();
    }
}
