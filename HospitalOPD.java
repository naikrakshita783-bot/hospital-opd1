import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.*;
import java.util.*;

public class HospitalOPD extends JFrame {
    CardLayout cards = new CardLayout();
    JPanel main = new JPanel(cards);
    JTextField suName, suEmail, suMobile, liEmail, hospInput, hospAddr, hospPhone, hospOPD, pName, pAge, pPhone, dName, dRoom, dTime, searchF, apptDateF, apptTimeF, searchDoc, searchPat;
    JPasswordField suPass, liPass;
    JComboBox<String> pDept, pDoctor, dDept, dAvail;
    JTable table, docTable, patTable;
    DefaultTableModel model, docModel, patModel;
    JLabel nowL, welcomeL, dateTimeL, printArea, myTokenInfoL, hospTitleL, hospTitleL2, hospTitleL3, hospTitleL4, hospTitleL5, hospTitleL6;
    ArrayList<String[]> doctors = new ArrayList<>(), tokens = new ArrayList<>(), users = new ArrayList<>();
    String[] logged = null;
    int tokenNo = 0;
    String lastToken = "";
    String hospitalName = "Karwar City Hospital";
    String hospitalAddress = "Karwar, Karnataka - 581301";
    String hospitalPhone = "08382-222222";
    String hospitalOPDTime = "OPD: 9 AM - 1 PM | 4 PM - 7 PM";

    public HospitalOPD() {
        setTitle("Hospital OPD - ADVANCED JAVA");
        setSize(1000, 650); setDefaultCloseOperation(3); setLocationRelativeTo(null);
        doctors.add(new String[]{"Dr. Sharma","General Medicine","Room 101","9 AM - 1 PM","Available","MBBS, MD"});
        doctors.add(new String[]{"Dr. Patil","Cardiology","Room 102","10 AM - 1 PM","Available","MBBS, DM"});
        doctors.add(new String[]{"Dr. Rao","Ortho","Room 103","4 PM - 7 PM","Available","MBBS, MS"});
        doctors.add(new String[]{"Dr. Shetty","Skin","Room 104","9 AM - 12 PM","Available","MBBS, MD"});
        loadUsers();
        main.add(welcomeScreen(), "WELCOME");
        main.add(signupScreen(), "SIGNUP");
        main.add(loginScreen(), "LOGIN");
        main.add(dashboardScreen(), "DASH");
        main.add(bookScreen(), "BOOK");
        main.add(tokensScreen(), "TOKENS");
        main.add(doctorsInfoScreen(), "DOCINFO");
        main.add(patientsInfoScreen(), "PATINFO");
        main.add(doctorsManageScreen(), "DOCMNG");
        main.add(hospitalScreen(), "HOSP");
        main.add(printScreen(), "PRINT");
        add(main);
        cards.show(main, "WELCOME");
        new java.util.Timer().scheduleAtFixedRate(new java.util.TimerTask(){ public void run(){ SwingUtilities.invokeLater(()->{
            dateTimeL.setText("📅 " + new SimpleDateFormat("EEEE, dd MMM yyyy | hh:mm:ss a").format(new Date()));
        }); }}, 0, 1000);
    }
    JButton bigBtn(String t, Color bg, Color fg){ JButton b=new JButton(t); b.setBackground(bg); b.setForeground(fg); b.setFont(new Font("Arial", Font.BOLD, 15)); b.setFocusPainted(false); return b; }
    JLabel hospHeader(String extra){
        JLabel l = new JLabel("🏥 " + hospitalName + " | " + extra, SwingConstants.CENTER);
        l.setFont(new Font("Arial", Font.BOLD, 18)); l.setForeground(new Color(30,64,175));
        return l;
    }
    void refreshHospLabels(){
        if(hospTitleL!=null) hospTitleL.setText("🏥 " + hospitalName);
        if(hospTitleL2!=null) hospTitleL2.setText("🏥 " + hospitalName + " - Dashboard");
        if(hospTitleL3!=null) hospTitleL3.setText("🏥 " + hospitalName + " - Doctors Information");
        if(hospTitleL4!=null) hospTitleL4.setText("🏥 " + hospitalName + " - Patients Information");
        if(hospTitleL5!=null) hospTitleL5.setText("🏥 " + hospitalName + " - Book Appointment");
        if(hospTitleL6!=null) hospTitleL6.setText("🏥 " + hospitalName + " - Hospital Settings");
        setTitle(hospitalName + " - OPD Token System");
    }
    JPanel welcomeScreen() {
        JPanel p = new JPanel(new BorderLayout()); p.setBackground(new Color(30,64,175));
        JPanel c = new JPanel(new GridLayout(0,1,10,10)); c.setBackground(new Color(30,64,175));
        c.setBorder(BorderFactory.createEmptyBorder(40,60,40,60));
        hospTitleL = new JLabel("🏥 " + hospitalName, SwingConstants.CENTER); hospTitleL.setForeground(Color.WHITE); hospTitleL.setFont(new Font("Arial", Font.BOLD, 32));
        JLabel addr = new JLabel(hospitalAddress + " | 📞 " + hospitalPhone, SwingConstants.CENTER); addr.setForeground(Color.WHITE);
        JLabel s = new JLabel("OPD Token System | ADVANCED JAVA PROJECT", SwingConstants.CENTER); s.setForeground(Color.WHITE); s.setFont(new Font("Arial", Font.PLAIN, 15));
        dateTimeL = new JLabel("", SwingConstants.CENTER); dateTimeL.setForeground(Color.WHITE);
        JButton login = bigBtn("🔐 LOGIN", Color.WHITE, new Color(30,64,175)); login.addActionListener(e -> cards.show(main, "LOGIN"));
        JButton signup = bigBtn("📝 SIGNUP - New Patient", new Color(22,163,74), Color.WHITE); signup.addActionListener(e -> cards.show(main, "SIGNUP"));
        JButton hosp = bigBtn("🏥 HOSPITAL INFO - Change Hospital Name", new Color(234,88,12), Color.WHITE); hosp.addActionListener(e -> cards.show(main, "HOSP"));
        JLabel f = new JLabel(hospitalOPDTime + " | Token is FREE | No Waiting", SwingConstants.CENTER); f.setForeground(Color.WHITE);
        c.add(hospTitleL); c.add(addr); c.add(s); c.add(dateTimeL); c.add(login); c.add(signup); c.add(hosp); c.add(f);
        p.add(c, BorderLayout.CENTER);
        return p;
    }
    JPanel signupScreen() {
        JPanel p = new JPanel(new GridLayout(0,1,4,4)); p.setBorder(BorderFactory.createEmptyBorder(15,100,15,100));
        p.add(hospHeader("Signup"));
        suName=new JTextField(); suEmail=new JTextField(); suMobile=new JTextField(); suPass=new JPasswordField();
        p.add(new JLabel("Full Name - Only Letters")); p.add(suName);
        p.add(new JLabel("Email")); p.add(suEmail);
        p.add(new JLabel("Mobile - 10 digits")); p.add(suMobile);
        p.add(new JLabel("Password - Min 4 chars")); p.add(suPass);
        JButton b = bigBtn("SIGNUP", new Color(22,163,74), Color.WHITE); b.addActionListener(e->doSignup()); p.add(b);
        JButton back = new JButton("← Back to Welcome"); back.addActionListener(e->cards.show(main,"WELCOME")); p.add(back);
        JButton toL = new JButton("Already have account? Login"); toL.addActionListener(e->cards.show(main,"LOGIN")); p.add(toL);
        return p;
    }
    JPanel loginScreen() {
        JPanel p = new JPanel(new GridLayout(0,1,5,5)); p.setBorder(BorderFactory.createEmptyBorder(40,120,40,120));
        p.add(hospHeader("Login"));
        liEmail=new JTextField(); liPass=new JPasswordField();
        p.add(new JLabel("Email")); p.add(liEmail);
        p.add(new JLabel("Password")); p.add(liPass);
        JButton b = bigBtn("LOGIN", new Color(37,99,235), Color.WHITE); b.addActionListener(e->doLogin()); p.add(b);
        JButton back = new JButton("← Back to Welcome"); back.addActionListener(e->cards.show(main,"WELCOME")); p.add(back);
        JButton toS = new JButton("New Patient? Signup"); toS.addActionListener(e->cards.show(main,"SIGNUP")); p.add(toS);
        return p;
    }
    JPanel dashboardScreen() {
        JPanel p = new JPanel(new BorderLayout());
        JPanel top = new JPanel(new GridLayout(2,1)); top.setBackground(new Color(30,64,175));
        hospTitleL2 = new JLabel("🏥 " + hospitalName + " - Dashboard", SwingConstants.CENTER); hospTitleL2.setForeground(Color.WHITE); hospTitleL2.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeL = new JLabel("", SwingConstants.CENTER); welcomeL.setForeground(Color.WHITE);
        top.add(hospTitleL2); top.add(welcomeL); p.add(top, BorderLayout.NORTH);
        JPanel mid = new JPanel(new GridLayout(3,2,12,12)); mid.setBorder(BorderFactory.createEmptyBorder(15,20,15,20));
        JButton b1 = bigBtn("🎫 Book Appointment / Token", new Color(22,163,74), Color.WHITE); b1.addActionListener(e->cards.show(main,"BOOK"));
        JButton b2 = bigBtn("📋 My Tokens / Live Queue", new Color(37,99,235), Color.WHITE); b2.addActionListener(e->{ render(); cards.show(main,"TOKENS"); });
        JButton b3 = bigBtn("👨‍⚕️ DOCTORS INFORMATION", new Color(234,88,12), Color.WHITE); b3.addActionListener(e->{ renderDoctorsInfo(); cards.show(main,"DOCINFO"); });
        JButton b4 = bigBtn("🧑‍🤝‍🧑 PATIENTS INFORMATION", new Color(147,51,234), Color.WHITE); b4.addActionListener(e->{ renderPatientsInfo(); cards.show(main,"PATINFO"); });
        JButton b5 = bigBtn("⚙️ DOCTORS - Add / Delete", new Color(100,116,139), Color.WHITE); b5.addActionListener(e->cards.show(main,"DOCMNG"));
        JButton b6 = bigBtn("🏥 HOSPITAL INFO - Change Name", new Color(13,148,136), Color.WHITE); b6.addActionListener(e->cards.show(main,"HOSP"));
        mid.add(b1); mid.add(b2); mid.add(b3); mid.add(b4); mid.add(b5); mid.add(b6); p.add(mid, BorderLayout.CENTER);
        JPanel bot = new JPanel(new FlowLayout());
        JButton logout=new JButton("Logout"); logout.addActionListener(e->{ logged=null; cards.show(main,"WELCOME"); });
        JButton printB=new JButton("🖨️ Print Token"); printB.addActionListener(e->cards.show(main,"PRINT"));
        bot.add(printB); bot.add(logout); p.add(bot, BorderLayout.SOUTH);
        return p;
    }
    JPanel hospitalScreen() {
        JPanel p = new JPanel(new GridLayout(0,1,4,4)); p.setBorder(BorderFactory.createEmptyBorder(15,80,15,80));
        hospTitleL6 = new JLabel("🏥 " + hospitalName + " - Hospital Settings", SwingConstants.CENTER); hospTitleL6.setFont(new Font("Arial", Font.BOLD, 18)); hospTitleL6.setForeground(new Color(30,64,175));
        p.add(hospTitleL6);
        hospInput=new JTextField(hospitalName); hospAddr=new JTextField(hospitalAddress); hospPhone=new JTextField(hospitalPhone); hospOPD=new JTextField(hospitalOPDTime);
        p.add(new JLabel("Hospital Name - Change Here - Shows Everywhere")); p.add(hospInput);
        p.add(new JLabel("Hospital Address")); p.add(hospAddr);
        p.add(new JLabel("Hospital Phone")); p.add(hospPhone);
        p.add(new JLabel("OPD Timing")); p.add(hospOPD);
        JButton save=bigBtn("💾 SAVE HOSPITAL INFO", new Color(22,163,74), Color.WHITE);
        save.addActionListener(e->{ hospitalName=hospInput.getText().trim(); hospitalAddress=hospAddr.getText().trim(); hospitalPhone=hospPhone.getText().trim(); hospitalOPDTime=hospOPD.getText().trim(); refreshHospLabels(); JOptionPane.showMessageDialog(this,"Hospital Info Saved!\n"+hospitalName); });
        p.add(save);
        JButton back=new JButton("← Back to Welcome / Dashboard"); back.addActionListener(e->{ if(logged!=null) cards.show(main,"DASH"); else cards.show(main,"WELCOME"); }); p.add(back);
        return p;
    }
    JPanel bookScreen() {
        JPanel p = new JPanel(new GridLayout(0,1,3,3)); p.setBorder(BorderFactory.createEmptyBorder(8,80,8,80));
        hospTitleL5 = new JLabel("🏥 " + hospitalName + " - Book Appointment", SwingConstants.CENTER); hospTitleL5.setFont(new Font("Arial", Font.BOLD, 16)); hospTitleL5.setForeground(new Color(30,64,175));
        p.add(hospTitleL5);
        pName=new JTextField(); pAge=new JTextField(); pPhone=new JTextField();
        pDept=new JComboBox<>(new String[]{"General Medicine","Cardiology","Ortho","Skin","Dental","Eye","Child"});
        pDoctor=new JComboBox<>(); apptDateF=new JTextField(new SimpleDateFormat("dd-MM-yyyy").format(new Date())); apptTimeF=new JTextField("11:00 AM");
        p.add(new JLabel("Patient Name")); p.add(pName);
        p.add(new JLabel("Age (1 to 120 only) - 400 NOT allowed")); p.add(pAge);
        p.add(new JLabel("Phone (10 digits only) - abcd NOT allowed")); p.add(pPhone);
        p.add(new JLabel("Department")); p.add(pDept);
        p.add(new JLabel("Doctor")); p.add(pDoctor);
        p.add(new JLabel("Appointment Date - DD-MM-YYYY")); p.add(apptDateF);
        p.add(new JLabel("Appointment Time - Ex: 11:00 AM")); p.add(apptTimeF);
        JButton gen=bigBtn("🎫 GENERATE TOKEN", new Color(22,163,74), Color.WHITE); gen.addActionListener(e->generateToken()); p.add(gen);
        JButton back=new JButton("← Back to Dashboard"); back.addActionListener(e->cards.show(main,"DASH")); p.add(back);
        pDept.addActionListener(e->loadDoctors()); loadDoctors();
        return p;
    }
    JPanel tokensScreen() {
        JPanel p = new JPanel(new BorderLayout());
        nowL=new JLabel("NOW SERVING: ---", SwingConstants.CENTER); nowL.setFont(new Font("Arial", Font.BOLD, 20)); nowL.setForeground(new Color(37,99,235));
        p.add(nowL, BorderLayout.NORTH);
        String[] cols={"Token","Patient","Age","Phone","Doctor","Room","Applied At","Appointment Date","Appointment Time","Status"};
        model=new DefaultTableModel(cols,0){ public boolean isCellEditable(int r,int c){ return false; } };
        table=new JTable(model); table.setRowHeight(22);
        p.add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel bot=new JPanel(new FlowLayout());
        searchF=new JTextField(12); JButton sB=new JButton("Search"); sB.addActionListener(e->render());
        JButton next=new JButton("NEXT TOKEN ▶"); next.setBackground(new Color(37,99,235)); next.setForeground(Color.WHITE); next.addActionListener(e->nextToken());
        JButton del=new JButton("Delete Selected"); del.setBackground(new Color(220,38,38)); del.setForeground(Color.WHITE); del.addActionListener(e->deleteToken());
        JButton back=new JButton("← Dashboard"); back.addActionListener(e->cards.show(main,"DASH"));
        JButton print=new JButton("🖨️ Print Screen"); print.addActionListener(e->cards.show(main,"PRINT"));
        bot.add(new JLabel("Search:")); bot.add(searchF); bot.add(sB); bot.add(next); bot.add(del); bot.add(print); bot.add(back);
        p.add(bot, BorderLayout.SOUTH);
        return p;
    }
    JPanel doctorsInfoScreen() {
        JPanel p = new JPanel(new BorderLayout());
        JPanel top = new JPanel(new BorderLayout());
        hospTitleL3 = new JLabel("🏥 " + hospitalName + " - Doctors Information", SwingConstants.CENTER); hospTitleL3.setFont(new Font("Arial", Font.BOLD, 18)); hospTitleL3.setForeground(new Color(30,64,175));
        top.add(hospTitleL3, BorderLayout.NORTH);
        JPanel sPanel = new JPanel(new FlowLayout()); searchDoc=new JTextField(20); JButton sB=new JButton("Search Doctor"); sB.addActionListener(e->renderDoctorsInfo());
        sPanel.add(new JLabel("Search Doctor / Dept:")); sPanel.add(searchDoc); sPanel.add(sB);
        top.add(sPanel, BorderLayout.SOUTH); p.add(top, BorderLayout.NORTH);
        String[] cols={"Doctor Name","Department","Room","Time","Status","Qualification","Patients Today"};
        docModel=new DefaultTableModel(cols,0){ public boolean isCellEditable(int r,int c){ return false; } };
        docTable=new JTable(docModel); docTable.setRowHeight(24);
        p.add(new JScrollPane(docTable), BorderLayout.CENTER);
        JPanel bot=new JPanel(new FlowLayout());
        JButton add=new JButton("+ Add / Manage Doctors"); add.addActionListener(e->cards.show(main,"DOCMNG"));
        JButton back=new JButton("← Dashboard"); back.addActionListener(e->cards.show(main,"DASH"));
        JButton pat=new JButton("See Patients Info →"); pat.addActionListener(e->{ renderPatientsInfo(); cards.show(main,"PATINFO"); });
        bot.add(add); bot.add(pat); bot.add(back); p.add(bot, BorderLayout.SOUTH);
        return p;
    }
    JPanel patientsInfoScreen() {
        JPanel p = new JPanel(new BorderLayout());
        JPanel top = new JPanel(new BorderLayout());
        hospTitleL4 = new JLabel("🏥 " + hospitalName + " - Patients Information", SwingConstants.CENTER); hospTitleL4.setFont(new Font("Arial", Font.BOLD, 18)); hospTitleL4.setForeground(new Color(30,64,175));
        top.add(hospTitleL4, BorderLayout.NORTH);
        JPanel sPanel = new JPanel(new FlowLayout()); searchPat=new JTextField(20); JButton sB=new JButton("Search Patient"); sB.addActionListener(e->renderPatientsInfo());
        sPanel.add(new JLabel("Search Patient / Token / Doctor:")); sPanel.add(searchPat); sPanel.add(sB);
        top.add(sPanel, BorderLayout.SOUTH); p.add(top, BorderLayout.NORTH);
        String[] cols={"Token","Patient Name","Age","Phone","Department","Doctor","Room","Applied At","Appointment","Status"};
        patModel=new DefaultTableModel(cols,0){ public boolean isCellEditable(int r,int c){ return false; } };
        patTable=new JTable(patModel); patTable.setRowHeight(24);
        p.add(new JScrollPane(patTable), BorderLayout.CENTER);
        JPanel bot=new JPanel(new FlowLayout());
        JButton del=new JButton("Delete Selected Patient"); del.setBackground(new Color(220,38,38)); del.setForeground(Color.WHITE);
        del.addActionListener(e->{ int r=patTable.getSelectedRow(); if(r==-1){ JOptionPane.showMessageDialog(this,"Select Patient Row"); return; } String tok=(String)patModel.getValueAt(r,0); for(int i=0;i<tokens.size();i++) if(tokens.get(i)[0].equals(tok)){ tokens.remove(i); break; } renderPatientsInfo(); render(); });
        JButton back=new JButton("← Dashboard"); back.addActionListener(e->cards.show(main,"DASH"));
        JButton doc=new JButton("See Doctors Info →"); doc.addActionListener(e->{ renderDoctorsInfo(); cards.show(main,"DOCINFO"); });
        bot.add(del); bot.add(doc); bot.add(back); p.add(bot, BorderLayout.SOUTH);
        return p;
    }
    JPanel doctorsManageScreen() {
        JPanel p = new JPanel(new GridLayout(0,1,4,4)); p.setBorder(BorderFactory.createEmptyBorder(15,80,15,80));
        p.add(new JLabel("👨‍⚕️ Doctors - Add / Delete - Manage"));
        dName=new JTextField(); dDept=new JComboBox<>(new String[]{"General Medicine","Cardiology","Ortho","Skin","Dental","Eye","Child"});
        dRoom=new JTextField(); dTime=new JTextField(); dAvail=new JComboBox<>(new String[]{"Available","On Leave"});
        p.add(new JLabel("Doctor Name")); p.add(dName);
        p.add(new JLabel("Department")); p.add(dDept);
        p.add(new JLabel("Room No")); p.add(dRoom);
        p.add(new JLabel("Time")); p.add(dTime);
        p.add(new JLabel("Available?")); p.add(dAvail);
        JButton add=bigBtn("+ ADD DOCTOR", new Color(37,99,235), Color.WHITE); add.addActionListener(e->addDoctor()); p.add(add);
        JButton del=new JButton("Delete Doctor - Enter Name"); del.addActionListener(e->deleteDoctorByName()); p.add(del);
        JButton view=new JButton("View Doctors Info Table →"); view.addActionListener(e->{ renderDoctorsInfo(); cards.show(main,"DOCINFO"); }); p.add(view);
        JButton back=new JButton("← Dashboard"); back.addActionListener(e->cards.show(main,"DASH")); p.add(back);
        return p;
    }
    JPanel printScreen() {
        JPanel p = new JPanel(new BorderLayout());
        printArea=new JLabel("", SwingConstants.CENTER); printArea.setFont(new Font("Arial", Font.PLAIN, 16));
        printArea.setBorder(BorderFactory.createDashedBorder(Color.BLACK, 5, 5));
        p.add(printArea, BorderLayout.CENTER);
        myTokenInfoL=new JLabel("No Token Yet - Book First", SwingConstants.CENTER); p.add(myTokenInfoL, BorderLayout.NORTH);
        JPanel bot=new JPanel(new FlowLayout());
        JButton printB=bigBtn("🖨️ PRINT TOKEN", new Color(147,51,234), Color.WHITE);
        printB.addActionListener(e->{ if(lastToken.isEmpty()){ JOptionPane.showMessageDialog(this,"No token yet. Book first."); return; } JOptionPane.showMessageDialog(this,"🖨️ Printing...\n\n"+lastToken+"\n\nPlease show this at counter."); });
        JButton back=new JButton("← Dashboard"); back.addActionListener(e->cards.show(main,"DASH"));
        bot.add(printB); bot.add(back); p.add(bot, BorderLayout.SOUTH);
        return p;
    }
    boolean isValidAge(String s){ try{ int n=Integer.parseInt(s.trim()); return n>=1 && n<=120; }catch(Exception e){ return false; } }
    boolean isValidPhone(String s){ return s.trim().matches("[6-9][0-9]{9}"); }
    boolean isValidName(String s){ return s.trim().matches("[A-Za-z ]{3,}"); }
    void doSignup(){
        String n=suName.getText().trim(), em=suEmail.getText().trim().toLowerCase(), mo=suMobile.getText().trim(), pw=new String(suPass.getPassword()).trim();
        if(!isValidName(n)){ JOptionPane.showMessageDialog(this,"❌ Invalid Name - Only Letters"); return; }
        if(!em.contains("@")){ JOptionPane.showMessageDialog(this,"❌ Enter Valid Email"); return; }
        if(!isValidPhone(mo)){ JOptionPane.showMessageDialog(this,"❌ Mobile must be 10 digits, numbers only."); return; }
        if(pw.length()<4){ JOptionPane.showMessageDialog(this,"Password min 4 chars"); return; }
        for(String[] u: users) if(u[1].equals(em)){ JOptionPane.showMessageDialog(this,"Email already registered. Login."); cards.show(main,"LOGIN"); return; }
        users.add(new String[]{n,em,mo,pw}); saveUsers();
        JOptionPane.showMessageDialog(this,"Signup Successful!\n"+n+" | "+em+" | "+mo+"\nNow Login");
        liEmail.setText(em); cards.show(main,"LOGIN");
    }
    void doLogin(){
        String em=liEmail.getText().trim().toLowerCase(), pw=new String(liPass.getPassword()).trim();
        for(String[] u: users) if(u[1].equals(em) && u[3].equals(pw)){ logged=u; welcomeL.setText("👋 Welcome, "+u[0]+" | "+u[2]+" | "+hospitalName); pName.setText(u[0]); pPhone.setText(u[2]); cards.show(main,"DASH"); return; }
        JOptionPane.showMessageDialog(this,"Wrong Email or Password! Signup first.");
    }
    void loadDoctors(){
        if(pDoctor==null) return;
        String dept=(String)pDept.getSelectedItem(); pDoctor.removeAllItems();
        for(String[] d: doctors) if(d[1].equals(dept) && d[4].equals("Available")) pDoctor.addItem(d[0]+" - "+d[2]+" ("+d[3]+")");
        if(pDoctor.getItemCount()==0) pDoctor.addItem("No Doctor Available");
    }
    void addDoctor(){
        String n=dName.getText().trim(), dept=(String)dDept.getSelectedItem(), room=dRoom.getText().trim(), time=dTime.getText().trim(), av=(String)dAvail.getSelectedItem();
        if(!isValidName(n)){ JOptionPane.showMessageDialog(this,"❌ Doctor Name - Only Letters"); return; }
        if(room.isEmpty() || time.isEmpty()){ JOptionPane.showMessageDialog(this,"Enter Room + Time"); return; }
        doctors.add(new String[]{n,dept,room,time,av,"MBBS"}); dName.setText(""); dRoom.setText(""); dTime.setText("");
        loadDoctors(); renderDoctorsInfo(); JOptionPane.showMessageDialog(this,"Doctor Added: "+n);
    }
    void deleteDoctorByName(){
        String name=JOptionPane.showInputDialog(this,"Enter Doctor Name to Delete");
        if(name==null) return;
        for(int i=0;i<doctors.size();i++) if(doctors.get(i)[0].equalsIgnoreCase(name.trim())){ doctors.remove(i); loadDoctors(); renderDoctorsInfo(); JOptionPane.showMessageDialog(this,"Doctor Deleted"); return; }
        JOptionPane.showMessageDialog(this,"Doctor Not Found");
    }
    void generateToken(){
        String name=pName.getText().trim(), ageS=pAge.getText().trim(), phone=pPhone.getText().trim();
        String dept=(String)pDept.getSelectedItem(), docSel=(String)pDoctor.getSelectedItem();
        String apptDate=apptDateF.getText().trim(), apptTime=apptTimeF.getText().trim();
        if(!isValidName(name)){ JOptionPane.showMessageDialog(this,"❌ Invalid Name - Only letters"); return; }
        if(!isValidAge(ageS)){ JOptionPane.showMessageDialog(this,"❌ Invalid Age! Must be 1 to 120.\n400 NOT allowed!"); return; }
        if(!isValidPhone(phone)){ JOptionPane.showMessageDialog(this,"❌ Invalid Phone! 10 digits, numbers only.\nabcd NOT allowed!"); return; }
        if(docSel==null || docSel.equals("No Doctor Available")){ JOptionPane.showMessageDialog(this,"No Doctor Available"); return; }
        if(apptDate.isEmpty() || apptTime.isEmpty()){ JOptionPane.showMessageDialog(this,"Select Appointment Date + Time"); return; }
        String docName=docSel.split(" - ")[0]; String room=""; for(String[] d: doctors) if(d[0].equals(docName)) room=d[2];
        tokenNo++; String token="T-"+tokenNo;
        String applied=new SimpleDateFormat("dd-MM-yyyy hh:mm a").format(new Date());
        String[] row={token,name,ageS,phone,docName,room,applied,apptDate,apptTime,"Waiting",dept};
        tokens.add(row);
        lastToken="Token: "+token+"\nHospital: "+hospitalName+"\nPatient: "+name+" | Age: "+ageS+" | Phone: "+phone+"\nDept: "+dept+" | Doctor: "+docName+" | Room: "+room+"\nApplied: "+applied+"\nAppointment: "+apptDate+" at "+apptTime;
        printArea.setText("<html><center><h2>🏥 "+hospitalName+"</h2><p>"+hospitalAddress+" | "+hospitalPhone+"</p><h1 style='font-size:50px'>"+token+"</h1><p><b>"+name+"</b> | Age "+ageS+"</p><p>"+dept+" | "+docName+" | Room "+room+"</p><p>Applied: "+applied+"</p><p style='color:red'><b>Appointment: "+apptDate+" at "+apptTime+"</b></p><p>Reach 10 min before</p></center></html>");
        myTokenInfoL.setText("Your Token: "+token+" | "+hospitalName+" | Appointment: "+apptDate+" at "+apptTime);
        render(); renderPatientsInfo(); renderDoctorsInfo();
        JOptionPane.showMessageDialog(this,"Token Generated!\n\n"+lastToken);
        cards.show(main,"PRINT");
    }
    void nextToken(){
        for(String[] t: tokens) if(t[9].equals("Waiting")){
            for(String[] x: tokens) if(x[9].equals("Serving")) x[9]="Done";
            t[9]="Serving"; nowL.setText("NOW SERVING: "+t[0]+" - "+t[1]+" | Doctor: "+t[4]+" | Room: "+t[5]+" | Appointment: "+t[7]+" "+t[8]);
            render(); renderPatientsInfo(); JOptionPane.showMessageDialog(this,"Calling Token: "+t[0]+"\n"+t[1]); return;
        }
        JOptionPane.showMessageDialog(this,"All patients served!");
    }
    void deleteToken(){
        int r=table.getSelectedRow(); if(r==-1){ JOptionPane.showMessageDialog(this,"Select Token Row"); return; }
        String tok=(String)model.getValueAt(r,0);
        for(int i=0;i<tokens.size();i++) if(tokens.get(i)[0].equals(tok)){ tokens.remove(i); break; }
        render(); renderPatientsInfo(); JOptionPane.showMessageDialog(this,"Token Deleted");
    }
    void render(){
        if(model==null) return;
        String q=searchF==null?"":searchF.getText().trim().toLowerCase(); model.setRowCount(0);
        for(String[] t: tokens) if(q.isEmpty() || t[1].toLowerCase().contains(q) || t[0].toLowerCase().contains(q)) model.addRow(new String[]{t[0],t[1],t[2],t[3],t[4],t[5],t[6],t[7],t[8],t[9]});
    }
    void renderDoctorsInfo(){
        if(docModel==null) return;
        String q=searchDoc==null?"":searchDoc.getText().trim().toLowerCase(); docModel.setRowCount(0);
        for(String[] d: doctors){
            int cnt=0; for(String[] t: tokens) if(t[4].equals(d[0])) cnt++;
            if(q.isEmpty() || d[0].toLowerCase().contains(q) || d[1].toLowerCase().contains(q))
                docModel.addRow(new String[]{d[0],d[1],d[2],d[3],d[4],d[5],String.valueOf(cnt)});
        }
    }
    void renderPatientsInfo(){
        if(patModel==null) return;
        String q=searchPat==null?"":searchPat.getText().trim().toLowerCase(); patModel.setRowCount(0);
        for(String[] t: tokens){
            String dept = t.length>10 ? t[10] : "";
            if(q.isEmpty() || t[1].toLowerCase().contains(q) || t[0].toLowerCase().contains(q) || t[4].toLowerCase().contains(q))
                patModel.addRow(new String[]{t[0],t[1],t[2],t[3],dept,t[4],t[5],t[6],t[7]+" "+t[8],t[9]});
        }
    }
    void saveUsers(){ try(PrintWriter p=new PrintWriter(new FileWriter("opd_users.txt"))){ for(String[] u: users) p.println(u[0]+","+u[1]+","+u[2]+","+u[3]); }catch(Exception e){} }
    void loadUsers(){ try{ File f=new File("opd_users.txt"); if(!f.exists()) return; BufferedReader b=new BufferedReader(new FileReader(f)); String l; while((l=b.readLine())!=null){ String[] p=l.split(",",4); if(p.length==4) users.add(p); } b.close(); }catch(Exception e){} }
    public static void main(String[] args){ SwingUtilities.invokeLater(()-> new HospitalOPD().setVisible(true)); }
}