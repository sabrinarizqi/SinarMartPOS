package form;

import sinarmart.LoginService;
import sinarmart.Shift;
import sinarmart.Transaksi;
import sinarmart.DetailTransaksi;
import sinarmart.Barang;
import sinarmart.*;
import java.awt.*;
import java.util.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/** Semua komponen visual berada di JFrame Form (.form + initComponents) NetBeans. */
public final class FormPemilik extends javax.swing.JFrame {
    private final DemoStore db = DemoStore.INSTANCE;
    public FormPemilik() {
        initComponents();
        setSize(1260, 800);
        setMinimumSize(new Dimension(1080, 720));
        setLocationRelativeTo(null);
        initializeUI();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        rootPanel = new javax.swing.JPanel();
        appHeader = new javax.swing.JPanel();
        appBrand = new javax.swing.JLabel();
        appActor = new javax.swing.JLabel();
        navPanel = new javax.swing.JPanel();
        btnNavDashboard = new javax.swing.JButton();
        btnNavHarga = new javax.swing.JButton();
        btnNavPenerimaan = new javax.swing.JButton();
        btnNavRetur = new javax.swing.JButton();
        btnNavLaporan = new javax.swing.JButton();
        btnNavShift = new javax.swing.JButton();
        btnNavHakAkses = new javax.swing.JButton();
        pageCards = new javax.swing.JPanel();
        tabDashboard = new javax.swing.JPanel();
        tabDashboardTitleArea = new javax.swing.JPanel();
        tabDashboardTitle = new javax.swing.JLabel();
        tabDashboardContent = new javax.swing.JPanel();
        ownerStatsStats = new javax.swing.JPanel();
        ownerStatsCard0 = new javax.swing.JPanel();
        ownerStatsStatLabel0 = new javax.swing.JLabel();
        ownerStatsStatValue0 = new javax.swing.JLabel();
        ownerStatsCard1 = new javax.swing.JPanel();
        ownerStatsStatLabel1 = new javax.swing.JLabel();
        ownerStatsStatValue1 = new javax.swing.JLabel();
        ownerStatsCard2 = new javax.swing.JPanel();
        ownerStatsStatLabel2 = new javax.swing.JLabel();
        ownerStatsStatValue2 = new javax.swing.JLabel();
        ownerStatsCard3 = new javax.swing.JPanel();
        ownerStatsStatLabel3 = new javax.swing.JLabel();
        ownerStatsStatValue3 = new javax.swing.JLabel();
        scrollTblAktivitas = new javax.swing.JScrollPane();
        tblAktivitas = new javax.swing.JTable();
        tabHarga = new javax.swing.JPanel();
        tabHargaTitleArea = new javax.swing.JPanel();
        tabHargaTitle = new javax.swing.JLabel();
        tabHargaContent = new javax.swing.JPanel();
        hargaFormFields = new javax.swing.JPanel();
        hargaFormFieldLabel0 = new javax.swing.JLabel();
        txtHargaKode = new javax.swing.JTextField();
        hargaFormFieldLabel1 = new javax.swing.JLabel();
        txtHargaJual = new javax.swing.JTextField();
        hargaFormFieldLabel2 = new javax.swing.JLabel();
        txtHargaMinimum = new javax.swing.JTextField();
        scrollTblHarga = new javax.swing.JScrollPane();
        tblHarga = new javax.swing.JTable();
        hargaActions = new javax.swing.JPanel();
        btnSimpanHarga = new javax.swing.JButton();
        btnRefreshHarga = new javax.swing.JButton();
        tabPenerimaan = new javax.swing.JPanel();
        tabPenerimaanTitleArea = new javax.swing.JPanel();
        tabPenerimaanTitle = new javax.swing.JLabel();
        scrollTblApproval = new javax.swing.JScrollPane();
        tblApproval = new javax.swing.JTable();
        approvalActions = new javax.swing.JPanel();
        btnSetujuiBarang = new javax.swing.JButton();
        btnTolakBarang = new javax.swing.JButton();
        btnRefreshApproval = new javax.swing.JButton();
        tabRetur = new javax.swing.JPanel();
        tabReturTitleArea = new javax.swing.JPanel();
        tabReturTitle = new javax.swing.JLabel();
        scrollTblApprovalRetur = new javax.swing.JScrollPane();
        tblApprovalRetur = new javax.swing.JTable();
        returnActions = new javax.swing.JPanel();
        btnSetujuiRetur = new javax.swing.JButton();
        btnTolakRetur = new javax.swing.JButton();
        btnRefreshRetur = new javax.swing.JButton();
        tabLaporan = new javax.swing.JPanel();
        tabLaporanTitleArea = new javax.swing.JPanel();
        tabLaporanTitle = new javax.swing.JLabel();
        tabLaporanContent = new javax.swing.JPanel();
        reportStatsStats = new javax.swing.JPanel();
        reportStatsCard0 = new javax.swing.JPanel();
        reportStatsStatLabel0 = new javax.swing.JLabel();
        reportStatsStatValue0 = new javax.swing.JLabel();
        reportStatsCard1 = new javax.swing.JPanel();
        reportStatsStatLabel1 = new javax.swing.JLabel();
        reportStatsStatValue1 = new javax.swing.JLabel();
        reportStatsCard2 = new javax.swing.JPanel();
        reportStatsStatLabel2 = new javax.swing.JLabel();
        reportStatsStatValue2 = new javax.swing.JLabel();
        reportStatsCard3 = new javax.swing.JPanel();
        reportStatsStatLabel3 = new javax.swing.JLabel();
        reportStatsStatValue3 = new javax.swing.JLabel();
        scrollTblLaporan = new javax.swing.JScrollPane();
        tblLaporan = new javax.swing.JTable();
        reportActions = new javax.swing.JPanel();
        btnRefreshLaporan = new javax.swing.JButton();
        tabShift = new javax.swing.JPanel();
        tabShiftTitleArea = new javax.swing.JPanel();
        tabShiftTitle = new javax.swing.JLabel();
        ownerShiftFields = new javax.swing.JPanel();
        ownerShiftFieldLabel0 = new javax.swing.JLabel();
        lblKasirShift = new javax.swing.JLabel();
        ownerShiftFieldLabel1 = new javax.swing.JLabel();
        lblOwnerShiftStatus = new javax.swing.JLabel();
        ownerShiftFieldLabel2 = new javax.swing.JLabel();
        lblOwnerModal = new javax.swing.JLabel();
        ownerShiftFieldLabel3 = new javax.swing.JLabel();
        lblOwnerTunai = new javax.swing.JLabel();
        ownerShiftFieldLabel4 = new javax.swing.JLabel();
        lblOwnerExpected = new javax.swing.JLabel();
        ownerShiftFieldLabel5 = new javax.swing.JLabel();
        lblOwnerFisik = new javax.swing.JLabel();
        ownerShiftFieldLabel6 = new javax.swing.JLabel();
        lblOwnerSelisih = new javax.swing.JLabel();
        monitorActions = new javax.swing.JPanel();
        btnRefreshShift = new javax.swing.JButton();
        tabHakAkses = new javax.swing.JPanel();
        tabHakAksesTitleArea = new javax.swing.JPanel();
        tabHakAksesTitle = new javax.swing.JLabel();
        scrollTblHakAkses = new javax.swing.JScrollPane();
        tblHakAkses = new javax.swing.JTable();
        roleAction = new javax.swing.JPanel();
        appFooter = new javax.swing.JPanel();
        btnKeluar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sinar Mart POS - Pemilik");

        rootPanel.setPreferredSize(new java.awt.Dimension(1180, 720));

        appHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 22, 15, 22));

        appBrand.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        appBrand.setText("SINAR MART POS");

        appActor.setText("Pemilik");

        javax.swing.GroupLayout appHeaderLayout = new javax.swing.GroupLayout(appHeader);
        appHeader.setLayout(appHeaderLayout);
        appHeaderLayout.setHorizontalGroup(
            appHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(appHeaderLayout.createSequentialGroup()
                .addComponent(appBrand)
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(appActor))
        );
        appHeaderLayout.setVerticalGroup(
            appHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(appBrand, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(appActor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        btnNavDashboard.setText("Dashboard");
        btnNavDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavDashboardActionPerformed(evt);
            }
        });

        btnNavHarga.setText("Harga & Minimum");
        btnNavHarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavHargaActionPerformed(evt);
            }
        });

        btnNavPenerimaan.setText("Barang Masuk");
        btnNavPenerimaan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavPenerimaanActionPerformed(evt);
            }
        });

        btnNavRetur.setText("Retur");
        btnNavRetur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavReturActionPerformed(evt);
            }
        });

        btnNavLaporan.setText("Laporan");
        btnNavLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavLaporanActionPerformed(evt);
            }
        });

        btnNavShift.setText("Shift Kasir");
        btnNavShift.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavShiftActionPerformed(evt);
            }
        });

        btnNavHakAkses.setText("Hak Akses");
        btnNavHakAkses.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavHakAksesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout navPanelLayout = new javax.swing.GroupLayout(navPanel);
        navPanel.setLayout(navPanelLayout);
        navPanelLayout.setHorizontalGroup(
            navPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(navPanelLayout.createSequentialGroup()
                .addComponent(btnNavDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavHarga, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavPenerimaan, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavRetur, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavShift, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavHakAkses, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        navPanelLayout.setVerticalGroup(
            navPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnNavDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavHarga, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavPenerimaan, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavRetur, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavShift, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavHakAkses, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pageCards.setLayout(new java.awt.CardLayout());

        tabDashboardTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabDashboardTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabDashboardTitle.setText("Dashboard Pemilik");
        tabDashboardTitle.setToolTipText("");

        javax.swing.GroupLayout tabDashboardTitleAreaLayout = new javax.swing.GroupLayout(tabDashboardTitleArea);
        tabDashboardTitleArea.setLayout(tabDashboardTitleAreaLayout);
        tabDashboardTitleAreaLayout.setHorizontalGroup(
            tabDashboardTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabDashboardTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabDashboardTitleAreaLayout.setVerticalGroup(
            tabDashboardTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabDashboardTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        ownerStatsStats.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 0, 12, 0));

        ownerStatsCard0.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        ownerStatsStatLabel0.setText("OMZET PENJUALAN");

        ownerStatsStatValue0.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        ownerStatsStatValue0.setText("Rp0");

        javax.swing.GroupLayout ownerStatsCard0Layout = new javax.swing.GroupLayout(ownerStatsCard0);
        ownerStatsCard0.setLayout(ownerStatsCard0Layout);
        ownerStatsCard0Layout.setHorizontalGroup(
            ownerStatsCard0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ownerStatsStatLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(ownerStatsStatValue0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        ownerStatsCard0Layout.setVerticalGroup(
            ownerStatsCard0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ownerStatsCard0Layout.createSequentialGroup()
                .addComponent(ownerStatsStatLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(ownerStatsStatValue0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        ownerStatsCard1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        ownerStatsStatLabel1.setText("LABA KOTOR");

        ownerStatsStatValue1.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        ownerStatsStatValue1.setText("Rp0");

        javax.swing.GroupLayout ownerStatsCard1Layout = new javax.swing.GroupLayout(ownerStatsCard1);
        ownerStatsCard1.setLayout(ownerStatsCard1Layout);
        ownerStatsCard1Layout.setHorizontalGroup(
            ownerStatsCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ownerStatsStatLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(ownerStatsStatValue1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        ownerStatsCard1Layout.setVerticalGroup(
            ownerStatsCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ownerStatsCard1Layout.createSequentialGroup()
                .addComponent(ownerStatsStatLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(ownerStatsStatValue1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        ownerStatsCard2.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        ownerStatsStatLabel2.setText("TRANSAKSI");

        ownerStatsStatValue2.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        ownerStatsStatValue2.setText("0");

        javax.swing.GroupLayout ownerStatsCard2Layout = new javax.swing.GroupLayout(ownerStatsCard2);
        ownerStatsCard2.setLayout(ownerStatsCard2Layout);
        ownerStatsCard2Layout.setHorizontalGroup(
            ownerStatsCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ownerStatsStatLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(ownerStatsStatValue2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        ownerStatsCard2Layout.setVerticalGroup(
            ownerStatsCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ownerStatsCard2Layout.createSequentialGroup()
                .addComponent(ownerStatsStatLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(ownerStatsStatValue2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        ownerStatsCard3.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        ownerStatsStatLabel3.setText("STOK MENIPIS");

        ownerStatsStatValue3.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        ownerStatsStatValue3.setText("0");

        javax.swing.GroupLayout ownerStatsCard3Layout = new javax.swing.GroupLayout(ownerStatsCard3);
        ownerStatsCard3.setLayout(ownerStatsCard3Layout);
        ownerStatsCard3Layout.setHorizontalGroup(
            ownerStatsCard3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ownerStatsStatLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(ownerStatsStatValue3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        ownerStatsCard3Layout.setVerticalGroup(
            ownerStatsCard3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ownerStatsCard3Layout.createSequentialGroup()
                .addComponent(ownerStatsStatLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(ownerStatsStatValue3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout ownerStatsStatsLayout = new javax.swing.GroupLayout(ownerStatsStats);
        ownerStatsStats.setLayout(ownerStatsStatsLayout);
        ownerStatsStatsLayout.setHorizontalGroup(
            ownerStatsStatsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ownerStatsStatsLayout.createSequentialGroup()
                .addComponent(ownerStatsCard0, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(ownerStatsCard1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(ownerStatsCard2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(ownerStatsCard3, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        ownerStatsStatsLayout.setVerticalGroup(
            ownerStatsStatsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ownerStatsCard0, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(ownerStatsCard1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(ownerStatsCard2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(ownerStatsCard3, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        tblAktivitas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"-", "-", "-", "Rp0", "-"}
            },
            new String [] {
                "No transaksi", "Waktu", "Metode", "Total", "Kirim"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblAktivitas.setViewportView(tblAktivitas);

        javax.swing.GroupLayout tabDashboardContentLayout = new javax.swing.GroupLayout(tabDashboardContent);
        tabDashboardContent.setLayout(tabDashboardContentLayout);
        tabDashboardContentLayout.setHorizontalGroup(
            tabDashboardContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ownerStatsStats, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblAktivitas, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabDashboardContentLayout.setVerticalGroup(
            tabDashboardContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabDashboardContentLayout.createSequentialGroup()
                .addComponent(ownerStatsStats, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblAktivitas, 0, 416, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tabDashboardLayout = new javax.swing.GroupLayout(tabDashboard);
        tabDashboard.setLayout(tabDashboardLayout);
        tabDashboardLayout.setHorizontalGroup(
            tabDashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabDashboardTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tabDashboardContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabDashboardLayout.setVerticalGroup(
            tabDashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabDashboardLayout.createSequentialGroup()
                .addComponent(tabDashboardTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(tabDashboardContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pageCards.add(tabDashboard, "DASHBOARD");

        tabHargaTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabHargaTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabHargaTitle.setText("Harga Jual & Stok Minimum");

        javax.swing.GroupLayout tabHargaTitleAreaLayout = new javax.swing.GroupLayout(tabHargaTitleArea);
        tabHargaTitleArea.setLayout(tabHargaTitleAreaLayout);
        tabHargaTitleAreaLayout.setHorizontalGroup(
            tabHargaTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabHargaTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabHargaTitleAreaLayout.setVerticalGroup(
            tabHargaTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabHargaTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        hargaFormFields.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));

        hargaFormFieldLabel0.setText("Kode barang");

        txtHargaKode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHargaKodeActionPerformed(evt);
            }
        });

        hargaFormFieldLabel1.setText("Harga jual baru (Rp)");

        txtHargaJual.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHargaJualActionPerformed(evt);
            }
        });

        hargaFormFieldLabel2.setText("Stok minimum");

        txtHargaMinimum.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtHargaMinimumActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout hargaFormFieldsLayout = new javax.swing.GroupLayout(hargaFormFields);
        hargaFormFields.setLayout(hargaFormFieldsLayout);
        hargaFormFieldsLayout.setHorizontalGroup(
            hargaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(hargaFormFieldsLayout.createSequentialGroup()
                .addGroup(hargaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(hargaFormFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(hargaFormFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(hargaFormFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10)
                .addGroup(hargaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtHargaKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtHargaJual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtHargaMinimum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        hargaFormFieldsLayout.setVerticalGroup(
            hargaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(hargaFormFieldsLayout.createSequentialGroup()
                .addGroup(hargaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(hargaFormFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtHargaKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(hargaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(hargaFormFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtHargaJual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(hargaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(hargaFormFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtHargaMinimum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        tblHarga.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"BRG-001", "Beras 5 kg", "Rp60.000", "Rp68.000", "10"}
            },
            new String [] {
                "Kode", "Barang", "Harga Beli", "Harga Jual", "Stok Minimum"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblHarga.setViewportView(tblHarga);

        javax.swing.GroupLayout tabHargaContentLayout = new javax.swing.GroupLayout(tabHargaContent);
        tabHargaContent.setLayout(tabHargaContentLayout);
        tabHargaContentLayout.setHorizontalGroup(
            tabHargaContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(hargaFormFields, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblHarga, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabHargaContentLayout.setVerticalGroup(
            tabHargaContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabHargaContentLayout.createSequentialGroup()
                .addComponent(hargaFormFields, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblHarga, 0, 331, Short.MAX_VALUE))
        );

        hargaActions.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnSimpanHarga.setText("Simpan pengaturan harga");
        btnSimpanHarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanHargaActionPerformed(evt);
            }
        });

        btnRefreshHarga.setText("Perbarui daftar");
        btnRefreshHarga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshHargaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout hargaActionsLayout = new javax.swing.GroupLayout(hargaActions);
        hargaActions.setLayout(hargaActionsLayout);
        hargaActionsLayout.setHorizontalGroup(
            hargaActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(hargaActionsLayout.createSequentialGroup()
                .addComponent(btnSimpanHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnRefreshHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        hargaActionsLayout.setVerticalGroup(
            hargaActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnRefreshHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(hargaActionsLayout.createSequentialGroup()
                .addComponent(btnSimpanHarga, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tabHargaLayout = new javax.swing.GroupLayout(tabHarga);
        tabHarga.setLayout(tabHargaLayout);
        tabHargaLayout.setHorizontalGroup(
            tabHargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabHargaTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tabHargaContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(hargaActions, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabHargaLayout.setVerticalGroup(
            tabHargaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabHargaLayout.createSequentialGroup()
                .addComponent(tabHargaTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(tabHargaContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(hargaActions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pageCards.add(tabHarga, "HARGA");

        tabPenerimaanTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabPenerimaanTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabPenerimaanTitle.setText("Persetujuan Barang Masuk");

        javax.swing.GroupLayout tabPenerimaanTitleAreaLayout = new javax.swing.GroupLayout(tabPenerimaanTitleArea);
        tabPenerimaanTitleArea.setLayout(tabPenerimaanTitleAreaLayout);
        tabPenerimaanTitleAreaLayout.setHorizontalGroup(
            tabPenerimaanTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabPenerimaanTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabPenerimaanTitleAreaLayout.setVerticalGroup(
            tabPenerimaanTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabPenerimaanTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        tblApproval.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"RCV-001", "Air Mineral", "PT Segar Abadi", "24", "22", "2", "Menunggu"}
            },
            new String [] {
                "ID", "Barang", "Pemasok", "Faktur", "Baik", "Rusak", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblApproval.setViewportView(tblApproval);

        approvalActions.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnSetujuiBarang.setText("Setujui terpilih");
        btnSetujuiBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSetujuiBarangActionPerformed(evt);
            }
        });

        btnTolakBarang.setText("Tolak penerimaan");
        btnTolakBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTolakBarangActionPerformed(evt);
            }
        });

        btnRefreshApproval.setText("Perbarui daftar");
        btnRefreshApproval.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshApprovalActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout approvalActionsLayout = new javax.swing.GroupLayout(approvalActions);
        approvalActions.setLayout(approvalActionsLayout);
        approvalActionsLayout.setHorizontalGroup(
            approvalActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(approvalActionsLayout.createSequentialGroup()
                .addComponent(btnSetujuiBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnTolakBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnRefreshApproval, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        approvalActionsLayout.setVerticalGroup(
            approvalActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnTolakBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnRefreshApproval, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(approvalActionsLayout.createSequentialGroup()
                .addComponent(btnSetujuiBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tabPenerimaanLayout = new javax.swing.GroupLayout(tabPenerimaan);
        tabPenerimaan.setLayout(tabPenerimaanLayout);
        tabPenerimaanLayout.setHorizontalGroup(
            tabPenerimaanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabPenerimaanTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblApproval, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(approvalActions, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabPenerimaanLayout.setVerticalGroup(
            tabPenerimaanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabPenerimaanLayout.createSequentialGroup()
                .addComponent(tabPenerimaanTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblApproval, 0, 458, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(approvalActions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pageCards.add(tabPenerimaan, "PENERIMAAN");

        tabReturTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabReturTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabReturTitle.setText("Persetujuan Retur");

        javax.swing.GroupLayout tabReturTitleAreaLayout = new javax.swing.GroupLayout(tabReturTitleArea);
        tabReturTitleArea.setLayout(tabReturTitleAreaLayout);
        tabReturTitleAreaLayout.setHorizontalGroup(
            tabReturTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabReturTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabReturTitleAreaLayout.setVerticalGroup(
            tabReturTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabReturTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        tblApprovalRetur.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"RTR-001", "TRX-DEMO-0007", "Teh Botol", "1", "Rp5.000", "Menunggu"}
            },
            new String [] {
                "ID", "Nomor transaksi", "Barang", "Jumlah", "Nilai", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblApprovalRetur.setViewportView(tblApprovalRetur);

        returnActions.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnSetujuiRetur.setText("Setujui retur");
        btnSetujuiRetur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSetujuiReturActionPerformed(evt);
            }
        });

        btnTolakRetur.setText("Tolak retur");
        btnTolakRetur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTolakReturActionPerformed(evt);
            }
        });

        btnRefreshRetur.setText("Perbarui daftar");
        btnRefreshRetur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshReturActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout returnActionsLayout = new javax.swing.GroupLayout(returnActions);
        returnActions.setLayout(returnActionsLayout);
        returnActionsLayout.setHorizontalGroup(
            returnActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(returnActionsLayout.createSequentialGroup()
                .addComponent(btnSetujuiRetur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnTolakRetur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnRefreshRetur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        returnActionsLayout.setVerticalGroup(
            returnActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnTolakRetur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnRefreshRetur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(returnActionsLayout.createSequentialGroup()
                .addComponent(btnSetujuiRetur, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tabReturLayout = new javax.swing.GroupLayout(tabRetur);
        tabRetur.setLayout(tabReturLayout);
        tabReturLayout.setHorizontalGroup(
            tabReturLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabReturTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblApprovalRetur, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(returnActions, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabReturLayout.setVerticalGroup(
            tabReturLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabReturLayout.createSequentialGroup()
                .addComponent(tabReturTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblApprovalRetur, 0, 449, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(returnActions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pageCards.add(tabRetur, "RETUR");

        tabLaporanTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabLaporanTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabLaporanTitle.setText("Laporan Penjualan");

        javax.swing.GroupLayout tabLaporanTitleAreaLayout = new javax.swing.GroupLayout(tabLaporanTitleArea);
        tabLaporanTitleArea.setLayout(tabLaporanTitleAreaLayout);
        tabLaporanTitleAreaLayout.setHorizontalGroup(
            tabLaporanTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabLaporanTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabLaporanTitleAreaLayout.setVerticalGroup(
            tabLaporanTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabLaporanTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        reportStatsStats.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 0, 12, 0));

        reportStatsCard0.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        reportStatsStatLabel0.setText("TUNAI");

        reportStatsStatValue0.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        reportStatsStatValue0.setText("Rp0");

        javax.swing.GroupLayout reportStatsCard0Layout = new javax.swing.GroupLayout(reportStatsCard0);
        reportStatsCard0.setLayout(reportStatsCard0Layout);
        reportStatsCard0Layout.setHorizontalGroup(
            reportStatsCard0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(reportStatsStatLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(reportStatsStatValue0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        reportStatsCard0Layout.setVerticalGroup(
            reportStatsCard0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(reportStatsCard0Layout.createSequentialGroup()
                .addComponent(reportStatsStatLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(reportStatsStatValue0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        reportStatsCard1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        reportStatsStatLabel1.setText("QRIS / TRANSFER");

        reportStatsStatValue1.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        reportStatsStatValue1.setText("Rp0");

        javax.swing.GroupLayout reportStatsCard1Layout = new javax.swing.GroupLayout(reportStatsCard1);
        reportStatsCard1.setLayout(reportStatsCard1Layout);
        reportStatsCard1Layout.setHorizontalGroup(
            reportStatsCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(reportStatsStatLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(reportStatsStatValue1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        reportStatsCard1Layout.setVerticalGroup(
            reportStatsCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(reportStatsCard1Layout.createSequentialGroup()
                .addComponent(reportStatsStatLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(reportStatsStatValue1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        reportStatsCard2.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        reportStatsStatLabel2.setText("TOTAL PENJUALAN");

        reportStatsStatValue2.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        reportStatsStatValue2.setText("Rp0");

        javax.swing.GroupLayout reportStatsCard2Layout = new javax.swing.GroupLayout(reportStatsCard2);
        reportStatsCard2.setLayout(reportStatsCard2Layout);
        reportStatsCard2Layout.setHorizontalGroup(
            reportStatsCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(reportStatsStatLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(reportStatsStatValue2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        reportStatsCard2Layout.setVerticalGroup(
            reportStatsCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(reportStatsCard2Layout.createSequentialGroup()
                .addComponent(reportStatsStatLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(reportStatsStatValue2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        reportStatsCard3.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        reportStatsStatLabel3.setText("LABA KOTOR");

        reportStatsStatValue3.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        reportStatsStatValue3.setText("Rp0");

        javax.swing.GroupLayout reportStatsCard3Layout = new javax.swing.GroupLayout(reportStatsCard3);
        reportStatsCard3.setLayout(reportStatsCard3Layout);
        reportStatsCard3Layout.setHorizontalGroup(
            reportStatsCard3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(reportStatsStatLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(reportStatsStatValue3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        reportStatsCard3Layout.setVerticalGroup(
            reportStatsCard3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(reportStatsCard3Layout.createSequentialGroup()
                .addComponent(reportStatsStatLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(reportStatsStatValue3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout reportStatsStatsLayout = new javax.swing.GroupLayout(reportStatsStats);
        reportStatsStats.setLayout(reportStatsStatsLayout);
        reportStatsStatsLayout.setHorizontalGroup(
            reportStatsStatsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(reportStatsStatsLayout.createSequentialGroup()
                .addComponent(reportStatsCard0, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(reportStatsCard1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(reportStatsCard2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(reportStatsCard3, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        reportStatsStatsLayout.setVerticalGroup(
            reportStatsStatsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(reportStatsCard0, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(reportStatsCard1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(reportStatsCard2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(reportStatsCard3, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        tblLaporan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"-", "-", "Rp0", "Rp0", "Rp0"}
            },
            new String [] {
                "No transaksi", "Metode", "Subtotal", "Diskon", "Total"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblLaporan.setViewportView(tblLaporan);

        javax.swing.GroupLayout tabLaporanContentLayout = new javax.swing.GroupLayout(tabLaporanContent);
        tabLaporanContent.setLayout(tabLaporanContentLayout);
        tabLaporanContentLayout.setHorizontalGroup(
            tabLaporanContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(reportStatsStats, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblLaporan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabLaporanContentLayout.setVerticalGroup(
            tabLaporanContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabLaporanContentLayout.createSequentialGroup()
                .addComponent(reportStatsStats, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblLaporan, 0, 336, Short.MAX_VALUE))
        );

        reportActions.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnRefreshLaporan.setText("Perbarui laporan");
        btnRefreshLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshLaporanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout reportActionsLayout = new javax.swing.GroupLayout(reportActions);
        reportActions.setLayout(reportActionsLayout);
        reportActionsLayout.setHorizontalGroup(
            reportActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnRefreshLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        reportActionsLayout.setVerticalGroup(
            reportActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(reportActionsLayout.createSequentialGroup()
                .addComponent(btnRefreshLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tabLaporanLayout = new javax.swing.GroupLayout(tabLaporan);
        tabLaporan.setLayout(tabLaporanLayout);
        tabLaporanLayout.setHorizontalGroup(
            tabLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabLaporanTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tabLaporanContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(reportActions, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabLaporanLayout.setVerticalGroup(
            tabLaporanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabLaporanLayout.createSequentialGroup()
                .addComponent(tabLaporanTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(tabLaporanContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(reportActions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pageCards.add(tabLaporan, "LAPORAN");

        tabShiftTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabShiftTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabShiftTitle.setText("Monitoring Shift Kasir");

        javax.swing.GroupLayout tabShiftTitleAreaLayout = new javax.swing.GroupLayout(tabShiftTitleArea);
        tabShiftTitleArea.setLayout(tabShiftTitleAreaLayout);
        tabShiftTitleAreaLayout.setHorizontalGroup(
            tabShiftTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabShiftTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabShiftTitleAreaLayout.setVerticalGroup(
            tabShiftTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabShiftTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        ownerShiftFields.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));

        ownerShiftFieldLabel0.setText("Nama kasir");

        lblKasirShift.setText("Rina");

        ownerShiftFieldLabel1.setText("Status");

        lblOwnerShiftStatus.setText("Belum buka");

        ownerShiftFieldLabel2.setText("Modal awal");

        lblOwnerModal.setText("Rp0");

        ownerShiftFieldLabel3.setText("Total penjualan tunai");

        lblOwnerTunai.setText("Rp0");

        ownerShiftFieldLabel4.setText("Uang seharusnya");

        lblOwnerExpected.setText("Rp0");

        ownerShiftFieldLabel5.setText("Uang fisik tercatat");

        lblOwnerFisik.setText("Rp0");

        ownerShiftFieldLabel6.setText("Selisih kas");

        lblOwnerSelisih.setText("Rp0");

        javax.swing.GroupLayout ownerShiftFieldsLayout = new javax.swing.GroupLayout(ownerShiftFields);
        ownerShiftFields.setLayout(ownerShiftFieldsLayout);
        ownerShiftFieldsLayout.setHorizontalGroup(
            ownerShiftFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ownerShiftFieldsLayout.createSequentialGroup()
                .addGroup(ownerShiftFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ownerShiftFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ownerShiftFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ownerShiftFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ownerShiftFieldLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ownerShiftFieldLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ownerShiftFieldLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ownerShiftFieldLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10)
                .addGroup(ownerShiftFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblKasirShift, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblOwnerShiftStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblOwnerModal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblOwnerTunai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblOwnerExpected, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblOwnerFisik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblOwnerSelisih, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        ownerShiftFieldsLayout.setVerticalGroup(
            ownerShiftFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ownerShiftFieldsLayout.createSequentialGroup()
                .addGroup(ownerShiftFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ownerShiftFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblKasirShift, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(ownerShiftFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ownerShiftFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblOwnerShiftStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(ownerShiftFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ownerShiftFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblOwnerModal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(ownerShiftFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ownerShiftFieldLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblOwnerTunai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(ownerShiftFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ownerShiftFieldLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblOwnerExpected, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(ownerShiftFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ownerShiftFieldLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblOwnerFisik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(ownerShiftFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ownerShiftFieldLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblOwnerSelisih, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        monitorActions.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnRefreshShift.setText("Perbarui monitoring");
        btnRefreshShift.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshShiftActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout monitorActionsLayout = new javax.swing.GroupLayout(monitorActions);
        monitorActions.setLayout(monitorActionsLayout);
        monitorActionsLayout.setHorizontalGroup(
            monitorActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnRefreshShift, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        monitorActionsLayout.setVerticalGroup(
            monitorActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(monitorActionsLayout.createSequentialGroup()
                .addComponent(btnRefreshShift, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tabShiftLayout = new javax.swing.GroupLayout(tabShift);
        tabShift.setLayout(tabShiftLayout);
        tabShiftLayout.setHorizontalGroup(
            tabShiftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabShiftTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(ownerShiftFields, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(monitorActions, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabShiftLayout.setVerticalGroup(
            tabShiftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabShiftLayout.createSequentialGroup()
                .addComponent(tabShiftTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(ownerShiftFields, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(monitorActions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pageCards.add(tabShift, "SHIFT");

        tabHakAksesTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabHakAksesTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabHakAksesTitle.setText("Hak Akses Sistem");

        javax.swing.GroupLayout tabHakAksesTitleAreaLayout = new javax.swing.GroupLayout(tabHakAksesTitleArea);
        tabHakAksesTitleArea.setLayout(tabHakAksesTitleAreaLayout);
        tabHakAksesTitleAreaLayout.setHorizontalGroup(
            tabHakAksesTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabHakAksesTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabHakAksesTitleAreaLayout.setVerticalGroup(
            tabHakAksesTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabHakAksesTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        tblHakAkses.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"Kelola stok", "Ya", "Ya", "Tidak"},
                {"Transaksi POS", "Ya", "Tidak", "Ya"},
                {"Laporan", "Ya", "Tidak", "Tidak"},
                {"Harga jual", "Ya", "Tidak", "Tidak"}
            },
            new String [] {
                "Fitur", "Pemilik", "Admin Gudang", "Kasir"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblHakAkses.setViewportView(tblHakAkses);

        roleAction.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        javax.swing.GroupLayout roleActionLayout = new javax.swing.GroupLayout(roleAction);
        roleAction.setLayout(roleActionLayout);
        roleActionLayout.setHorizontalGroup(
            roleActionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        roleActionLayout.setVerticalGroup(
            roleActionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 16, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout tabHakAksesLayout = new javax.swing.GroupLayout(tabHakAkses);
        tabHakAkses.setLayout(tabHakAksesLayout);
        tabHakAksesLayout.setHorizontalGroup(
            tabHakAksesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabHakAksesTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblHakAkses, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(roleAction, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabHakAksesLayout.setVerticalGroup(
            tabHakAksesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabHakAksesLayout.createSequentialGroup()
                .addComponent(tabHakAksesTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblHakAkses, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 281, Short.MAX_VALUE)
                .addComponent(roleAction, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pageCards.add(tabHakAkses, "HAKAKSES");

        appFooter.setBorder(javax.swing.BorderFactory.createEmptyBorder(9, 17, 9, 17));

        btnKeluar.setText("Keluar");
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout appFooterLayout = new javax.swing.GroupLayout(appFooter);
        appFooter.setLayout(appFooterLayout);
        appFooterLayout.setHorizontalGroup(
            appFooterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(appFooterLayout.createSequentialGroup()
                .addContainerGap(1074, Short.MAX_VALUE)
                .addComponent(btnKeluar))
        );
        appFooterLayout.setVerticalGroup(
            appFooterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnKeluar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout rootPanelLayout = new javax.swing.GroupLayout(rootPanel);
        rootPanel.setLayout(rootPanelLayout);
        rootPanelLayout.setHorizontalGroup(
            rootPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(appHeader, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(navPanel, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pageCards, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(appFooter, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        rootPanelLayout.setVerticalGroup(
            rootPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(rootPanelLayout.createSequentialGroup()
                .addComponent(appHeader, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(navPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(pageCards, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(6, 6, 6)
                .addComponent(appFooter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(rootPanel, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(rootPanel, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    // </editor-fold>


    private static String money(long n) {return "Rp" + String.format(java.util.Locale.forLanguageTag("id-ID"), "%,d", n);}
    private static long number(String s, String label) {
        try { return Long.parseLong(s.trim().replace(".", "").replace(",", "")); }
        catch(Exception e) {throw new IllegalArgumentException(label + " harus berupa angka.");}
    }
    private static int qty(String s, String label) {
        long n=number(s,label);if(n<0 || n>1000000)throw new IllegalArgumentException(label+" di luar batas.");return (int)n;
    }
    private static DefaultTableModel model(Object[][] rows, String...columns) {
        return new DefaultTableModel(rows,columns){@Override public boolean isCellEditable(int r,int c){return false;}};
    }
    private void error(Exception e){JOptionPane.showMessageDialog(this,e.getMessage(),"Kesalahan",JOptionPane.ERROR_MESSAGE);}
    private void info(String msg){JOptionPane.showMessageDialog(this,msg,"Sinar Mart",JOptionPane.INFORMATION_MESSAGE);}
    private void logout(){LoginService.logout();dispose();new FormLogin().setVisible(true);}

    private void initializeUI(){
        refreshAll();
    }
    private void refreshAll(){
        java.util.List<Object[]> prices=new ArrayList<>();for(Barang b:db.daftarBarang())prices.add(new Object[]{b.getKode(),b.getNama(),money(b.getHargaBeli()),money(b.getHargaJual()),b.getStokMinimum()});
        tblHarga.setModel(model(prices.toArray(new Object[0][]),"Kode","Barang","Harga Beli","Harga Jual","Stok Minimum"));
        java.util.List<Object[]> incoming=new ArrayList<>();for(DemoStore.Penerimaan p:db.daftarPenerimaan())incoming.add(new Object[]{p.id,p.namaBarang,p.pemasok,p.jumlahFaktur,p.jumlahBaik,p.jumlahRusak,p.status});
        tblApproval.setModel(model(incoming.toArray(new Object[0][]),"ID","Barang","Pemasok","Faktur","Baik","Rusak","Status"));
        java.util.List<Object[]> refunds=new ArrayList<>();for(DemoStore.Retur r:db.daftarRetur())refunds.add(new Object[]{r.id,r.nomorTransaksi,r.namaBarang,r.jumlah,money(r.nominal),r.status});
        tblApprovalRetur.setModel(model(refunds.toArray(new Object[0][]),"ID","Nomor transaksi","Barang","Jumlah","Nilai","Status"));
        java.util.List<Object[]> sales=new ArrayList<>(),activity=new ArrayList<>();
        for(Transaksi t:db.daftarTransaksi()){
            sales.add(new Object[]{t.getNomor(),t.getMetode(),money(t.getSubtotal()),money(t.getDiskon()),money(t.getTotal())});
            activity.add(new Object[]{t.getNomor(),t.getWaktu().toString().replace('T',' '),t.getMetode(),money(t.getTotal()),t.getStatusKirim()});
        }
        tblLaporan.setModel(model(sales.toArray(new Object[0][]),"No transaksi","Metode","Subtotal","Diskon","Total"));
        tblAktivitas.setModel(model(activity.toArray(new Object[0][]),"No transaksi","Waktu","Metode","Total","Kirim"));
        ownerStatsStatValue0.setText(money(db.omzet()));ownerStatsStatValue1.setText(money(db.labaKotorEstimasi()));ownerStatsStatValue2.setText(""+sales.size());ownerStatsStatValue3.setText(""+db.barangMenipis());
        reportStatsStatValue0.setText(money(db.totalTunai()));reportStatsStatValue1.setText(money(db.totalNonTunai()));reportStatsStatValue2.setText(money(db.omzet()));reportStatsStatValue3.setText(money(db.labaKotorEstimasi()));
        Shift s=db.getShift();lblOwnerShiftStatus.setText(s==null?"Belum dibuka":s.isTerbuka()?"Aktif":"Tertutup");
        lblOwnerModal.setText(money(s==null?0:s.getModalAwal()));lblOwnerTunai.setText(money(s==null?0:s.getPenjualanTunai()));
        lblOwnerExpected.setText(money(s==null?0:s.seharusnya()));lblOwnerFisik.setText(money(s==null?0:s.getUangFisik()));
        lblOwnerSelisih.setText(money(s==null?0:s.getSelisih()));
    }
    private void savePrice(){
        try{db.aturHarga(txtHargaKode.getText().trim(),number(txtHargaJual.getText(),"Harga jual"),qty(txtHargaMinimum.getText(),"Stok minimum"),true);
            info("Harga dan batas stok minimum disimpan.");refreshAll();
        }catch(Exception e){error(e);}
    }
    private void reviewReceipt(boolean approve){
        try{int row=tblApproval.getSelectedRow();if(row<0)throw new IllegalArgumentException("Pilih penerimaan barang.");
            String id=tblApproval.getValueAt(row,0).toString();for(DemoStore.Penerimaan p:db.daftarPenerimaan())if(p.id.equals(id)){
                if(approve)db.setujuiPenerimaan(p);else db.tolakPenerimaan(p);info("Keputusan tersimpan.");refreshAll();return;
            }
        }catch(Exception e){error(e);}
    }
    private void reviewReturn(boolean approve){
        try{int row=tblApprovalRetur.getSelectedRow();if(row<0)throw new IllegalArgumentException("Pilih pengajuan retur.");
            String id=tblApprovalRetur.getValueAt(row,0).toString();for(DemoStore.Retur p:db.daftarRetur())if(p.id.equals(id)){
                if(approve)db.setujuiRetur(p);else db.tolakRetur(p);info("Keputusan retur tersimpan.");refreshAll();return;
            }
        }catch(Exception e){error(e);}
    }


    /** Filter laporan harian, mingguan, atau bulanan sesuai P6; tidak memodifikasi transaksi. */
    private void pilihPeriodeLaporan() {
        String[] opsi={"Hari ini","7 hari terakhir","Bulan ini","Semua transaksi"};
        String pilihan=(String)JOptionPane.showInputDialog(this,"Pilih periode laporan:","Filter Laporan",
                JOptionPane.QUESTION_MESSAGE,null,opsi,opsi[3]);
        if(pilihan==null)return;
        java.time.LocalDate hari=java.time.LocalDate.now();
        java.util.List<Object[]> rows=new ArrayList<>();
        long tunai=0,nonTunai=0,omzet=0,laba=0;
        Map<String,Integer> terlaris=new HashMap<>();
        for(Transaksi t:db.daftarTransaksi()) {
            java.time.LocalDate tanggal=t.getWaktu().toLocalDate();
            boolean cocok=switch(pilihan) {
                case "Hari ini"->tanggal.equals(hari);
                case "7 hari terakhir"->!tanggal.isBefore(hari.minusDays(6))&&!tanggal.isAfter(hari);
                case "Bulan ini"->tanggal.getYear()==hari.getYear()&&tanggal.getMonth()==hari.getMonth();
                default->true;
            };
            if(!cocok)continue;
            rows.add(new Object[]{t.getNomor(),t.getMetode(),money(t.getSubtotal()),money(t.getDiskon()),money(t.getTotal())});
            omzet+=t.getTotal();if("Tunai".equals(t.getMetode()))tunai+=t.getTotal();else nonTunai+=t.getTotal();
            long modal=0;
            for(DetailTransaksi d:t.getDetail()) {
                modal+=d.getHargaBeli()*d.getJumlah();
                terlaris.merge(d.getNamaBarang(),d.getJumlah(),Integer::sum);
            }
            laba+=t.getTotal()-modal;
        }
        tblLaporan.setModel(model(rows.toArray(new Object[0][]),"No transaksi","Metode","Subtotal","Diskon","Total"));
        reportStatsStatValue0.setText(money(tunai));reportStatsStatValue1.setText(money(nonTunai));
        reportStatsStatValue2.setText(money(omzet));reportStatsStatValue3.setText(money(laba));
        String top=terlaris.entrySet().stream().sorted((a,b)->Integer.compare(b.getValue(),a.getValue()))
            .limit(3).map(e->e.getKey()+" ("+e.getValue()+")").collect(java.util.stream.Collectors.joining(", "));
        info("Periode: "+pilihan+"\nJumlah transaksi: "+rows.size()+"\nBarang terlaris: "+(top.isBlank()?"Belum ada":top));
    }

    
    private void tampilkanHalaman(String kartu) {
        java.awt.CardLayout pengatur = (java.awt.CardLayout) pageCards.getLayout();
        pengatur.show(pageCards, kartu);
    }

    private void btnNavDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavDashboardActionPerformed
        tampilkanHalaman("DASHBOARD");
    }//GEN-LAST:event_btnNavDashboardActionPerformed

    private void btnNavHargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavHargaActionPerformed
        tampilkanHalaman("HARGA");
    }//GEN-LAST:event_btnNavHargaActionPerformed

    private void btnNavPenerimaanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavPenerimaanActionPerformed
        tampilkanHalaman("PENERIMAAN");
    }//GEN-LAST:event_btnNavPenerimaanActionPerformed

    private void btnNavReturActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavReturActionPerformed
        tampilkanHalaman("RETUR");
    }//GEN-LAST:event_btnNavReturActionPerformed

    private void btnNavLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavLaporanActionPerformed
        tampilkanHalaman("LAPORAN");
    }//GEN-LAST:event_btnNavLaporanActionPerformed

    private void btnNavShiftActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavShiftActionPerformed
        tampilkanHalaman("SHIFT");
    }//GEN-LAST:event_btnNavShiftActionPerformed

    private void btnNavHakAksesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavHakAksesActionPerformed
        tampilkanHalaman("HAKAKSES");
    }//GEN-LAST:event_btnNavHakAksesActionPerformed

    // Action events managed by GUI Builder. Double-click JButton in Design to edit handlers.
    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        logout();
    }//GEN-LAST:event_btnKeluarActionPerformed

    private void btnSimpanHargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanHargaActionPerformed
        savePrice();
    }//GEN-LAST:event_btnSimpanHargaActionPerformed

    private void btnRefreshHargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshHargaActionPerformed
        refreshAll();
    }//GEN-LAST:event_btnRefreshHargaActionPerformed

    private void btnSetujuiBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSetujuiBarangActionPerformed
        reviewReceipt(true);
    }//GEN-LAST:event_btnSetujuiBarangActionPerformed

    private void btnTolakBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTolakBarangActionPerformed
        reviewReceipt(false);
    }//GEN-LAST:event_btnTolakBarangActionPerformed

    private void btnRefreshApprovalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshApprovalActionPerformed
        refreshAll();
    }//GEN-LAST:event_btnRefreshApprovalActionPerformed

    private void btnSetujuiReturActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSetujuiReturActionPerformed
        reviewReturn(true);
    }//GEN-LAST:event_btnSetujuiReturActionPerformed

    private void btnTolakReturActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTolakReturActionPerformed
        reviewReturn(false);
    }//GEN-LAST:event_btnTolakReturActionPerformed

    private void btnRefreshReturActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshReturActionPerformed
        refreshAll();
    }//GEN-LAST:event_btnRefreshReturActionPerformed

    private void btnRefreshLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshLaporanActionPerformed
        refreshAll();pilihPeriodeLaporan();
    }//GEN-LAST:event_btnRefreshLaporanActionPerformed

    private void btnRefreshShiftActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshShiftActionPerformed
        refreshAll();
    }//GEN-LAST:event_btnRefreshShiftActionPerformed


    // Additional events available directly from the GUI Builder (Design > Source).
    private void txtHargaKodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHargaKodeActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtHargaKodeActionPerformed

    private void txtHargaJualActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHargaJualActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtHargaJualActionPerformed

    private void txtHargaMinimumActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtHargaMinimumActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtHargaMinimumActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel appActor;
    private javax.swing.JLabel appBrand;
    private javax.swing.JPanel appFooter;
    private javax.swing.JPanel appHeader;
    private javax.swing.JPanel approvalActions;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnNavDashboard;
    private javax.swing.JButton btnNavHakAkses;
    private javax.swing.JButton btnNavHarga;
    private javax.swing.JButton btnNavLaporan;
    private javax.swing.JButton btnNavPenerimaan;
    private javax.swing.JButton btnNavRetur;
    private javax.swing.JButton btnNavShift;
    private javax.swing.JButton btnRefreshApproval;
    private javax.swing.JButton btnRefreshHarga;
    private javax.swing.JButton btnRefreshLaporan;
    private javax.swing.JButton btnRefreshRetur;
    private javax.swing.JButton btnRefreshShift;
    private javax.swing.JButton btnSetujuiBarang;
    private javax.swing.JButton btnSetujuiRetur;
    private javax.swing.JButton btnSimpanHarga;
    private javax.swing.JButton btnTolakBarang;
    private javax.swing.JButton btnTolakRetur;
    private javax.swing.JPanel hargaActions;
    private javax.swing.JLabel hargaFormFieldLabel0;
    private javax.swing.JLabel hargaFormFieldLabel1;
    private javax.swing.JLabel hargaFormFieldLabel2;
    private javax.swing.JPanel hargaFormFields;
    private javax.swing.JLabel lblKasirShift;
    private javax.swing.JLabel lblOwnerExpected;
    private javax.swing.JLabel lblOwnerFisik;
    private javax.swing.JLabel lblOwnerModal;
    private javax.swing.JLabel lblOwnerSelisih;
    private javax.swing.JLabel lblOwnerShiftStatus;
    private javax.swing.JLabel lblOwnerTunai;
    private javax.swing.JPanel monitorActions;
    private javax.swing.JPanel navPanel;
    private javax.swing.JLabel ownerShiftFieldLabel0;
    private javax.swing.JLabel ownerShiftFieldLabel1;
    private javax.swing.JLabel ownerShiftFieldLabel2;
    private javax.swing.JLabel ownerShiftFieldLabel3;
    private javax.swing.JLabel ownerShiftFieldLabel4;
    private javax.swing.JLabel ownerShiftFieldLabel5;
    private javax.swing.JLabel ownerShiftFieldLabel6;
    private javax.swing.JPanel ownerShiftFields;
    private javax.swing.JPanel ownerStatsCard0;
    private javax.swing.JPanel ownerStatsCard1;
    private javax.swing.JPanel ownerStatsCard2;
    private javax.swing.JPanel ownerStatsCard3;
    private javax.swing.JLabel ownerStatsStatLabel0;
    private javax.swing.JLabel ownerStatsStatLabel1;
    private javax.swing.JLabel ownerStatsStatLabel2;
    private javax.swing.JLabel ownerStatsStatLabel3;
    private javax.swing.JLabel ownerStatsStatValue0;
    private javax.swing.JLabel ownerStatsStatValue1;
    private javax.swing.JLabel ownerStatsStatValue2;
    private javax.swing.JLabel ownerStatsStatValue3;
    private javax.swing.JPanel ownerStatsStats;
    private javax.swing.JPanel pageCards;
    private javax.swing.JPanel reportActions;
    private javax.swing.JPanel reportStatsCard0;
    private javax.swing.JPanel reportStatsCard1;
    private javax.swing.JPanel reportStatsCard2;
    private javax.swing.JPanel reportStatsCard3;
    private javax.swing.JLabel reportStatsStatLabel0;
    private javax.swing.JLabel reportStatsStatLabel1;
    private javax.swing.JLabel reportStatsStatLabel2;
    private javax.swing.JLabel reportStatsStatLabel3;
    private javax.swing.JLabel reportStatsStatValue0;
    private javax.swing.JLabel reportStatsStatValue1;
    private javax.swing.JLabel reportStatsStatValue2;
    private javax.swing.JLabel reportStatsStatValue3;
    private javax.swing.JPanel reportStatsStats;
    private javax.swing.JPanel returnActions;
    private javax.swing.JPanel roleAction;
    private javax.swing.JPanel rootPanel;
    private javax.swing.JScrollPane scrollTblAktivitas;
    private javax.swing.JScrollPane scrollTblApproval;
    private javax.swing.JScrollPane scrollTblApprovalRetur;
    private javax.swing.JScrollPane scrollTblHakAkses;
    private javax.swing.JScrollPane scrollTblHarga;
    private javax.swing.JScrollPane scrollTblLaporan;
    private javax.swing.JPanel tabDashboard;
    private javax.swing.JPanel tabDashboardContent;
    private javax.swing.JLabel tabDashboardTitle;
    private javax.swing.JPanel tabDashboardTitleArea;
    private javax.swing.JPanel tabHakAkses;
    private javax.swing.JLabel tabHakAksesTitle;
    private javax.swing.JPanel tabHakAksesTitleArea;
    private javax.swing.JPanel tabHarga;
    private javax.swing.JPanel tabHargaContent;
    private javax.swing.JLabel tabHargaTitle;
    private javax.swing.JPanel tabHargaTitleArea;
    private javax.swing.JPanel tabLaporan;
    private javax.swing.JPanel tabLaporanContent;
    private javax.swing.JLabel tabLaporanTitle;
    private javax.swing.JPanel tabLaporanTitleArea;
    private javax.swing.JPanel tabPenerimaan;
    private javax.swing.JLabel tabPenerimaanTitle;
    private javax.swing.JPanel tabPenerimaanTitleArea;
    private javax.swing.JPanel tabRetur;
    private javax.swing.JLabel tabReturTitle;
    private javax.swing.JPanel tabReturTitleArea;
    private javax.swing.JPanel tabShift;
    private javax.swing.JLabel tabShiftTitle;
    private javax.swing.JPanel tabShiftTitleArea;
    private javax.swing.JTable tblAktivitas;
    private javax.swing.JTable tblApproval;
    private javax.swing.JTable tblApprovalRetur;
    private javax.swing.JTable tblHakAkses;
    private javax.swing.JTable tblHarga;
    private javax.swing.JTable tblLaporan;
    private javax.swing.JTextField txtHargaJual;
    private javax.swing.JTextField txtHargaKode;
    private javax.swing.JTextField txtHargaMinimum;
    // End of variables declaration//GEN-END:variables
}
