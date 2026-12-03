package form;

import sinarmart.LoginService;
import sinarmart.Struk;
import sinarmart.Shift;
import sinarmart.PembayaranNonTunai;
import sinarmart.Pembayaran;
import sinarmart.PembayaranTunai;
import sinarmart.Transaksi;
import sinarmart.Barang;
import sinarmart.*;
import java.awt.*;
import java.util.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public final class FormKasir extends javax.swing.JFrame {
    private final DemoStore db = DemoStore.INSTANCE;
    public FormKasir() {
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
        btnNavTransaksi = new javax.swing.JButton();
        btnNavRiwayat = new javax.swing.JButton();
        btnNavShift = new javax.swing.JButton();
        btnNavSinkron = new javax.swing.JButton();
        btnNavRetur = new javax.swing.JButton();
        pageCards = new javax.swing.JPanel();
        tabDashboard = new javax.swing.JPanel();
        tabDashboardTitleArea = new javax.swing.JPanel();
        tabDashboardTitle = new javax.swing.JLabel();
        tabDashboardContent = new javax.swing.JPanel();
        kasirStats = new javax.swing.JPanel();
        kasirCard0 = new javax.swing.JPanel();
        kasirStatLabel0 = new javax.swing.JLabel();
        kasirStatValue0 = new javax.swing.JLabel();
        kasirCard1 = new javax.swing.JPanel();
        kasirStatLabel1 = new javax.swing.JLabel();
        kasirStatValue1 = new javax.swing.JLabel();
        kasirCard2 = new javax.swing.JPanel();
        kasirStatLabel2 = new javax.swing.JLabel();
        kasirStatValue2 = new javax.swing.JLabel();
        kasirCard3 = new javax.swing.JPanel();
        kasirStatLabel3 = new javax.swing.JLabel();
        kasirStatValue3 = new javax.swing.JLabel();
        scrollTblAktivitas = new javax.swing.JScrollPane();
        tblAktivitas = new javax.swing.JTable();
        kasirDashAction = new javax.swing.JPanel();
        btnKeTransaksi = new javax.swing.JButton();
        btnKeShift = new javax.swing.JButton();
        tabTransaksi = new javax.swing.JPanel();
        tabTransaksiTitleArea = new javax.swing.JPanel();
        tabTransaksiTitle = new javax.swing.JLabel();
        transBody = new javax.swing.JPanel();
        transactionLeft = new javax.swing.JPanel();
        productTools = new javax.swing.JPanel();
        txtCariBarang = new javax.swing.JTextField();
        btnCariBarang = new javax.swing.JButton();
        cmbFilterKategori = new javax.swing.JComboBox();
        scrollTblProduk = new javax.swing.JScrollPane();
        tblProduk = new javax.swing.JTable();
        addToCart = new javax.swing.JPanel();
        lblJumlahBeli = new javax.swing.JLabel();
        txtJumlahBeli = new javax.swing.JTextField();
        btnTambahKeranjang = new javax.swing.JButton();
        transactionRight = new javax.swing.JPanel();
        lblKeranjangTitle = new javax.swing.JLabel();
        scrollTblKeranjang = new javax.swing.JScrollPane();
        tblKeranjang = new javax.swing.JTable();
        summaryWrapper = new javax.swing.JPanel();
        summaryFields = new javax.swing.JPanel();
        summaryFieldLabel0 = new javax.swing.JLabel();
        lblSubtotal = new javax.swing.JLabel();
        summaryFieldLabel1 = new javax.swing.JLabel();
        lblDiskon = new javax.swing.JLabel();
        summaryFieldLabel2 = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        summaryFieldLabel3 = new javax.swing.JLabel();
        cmbMetode = new javax.swing.JComboBox();
        summaryFieldLabel4 = new javax.swing.JLabel();
        txtNominal = new javax.swing.JTextField();
        summaryFieldLabel5 = new javax.swing.JLabel();
        lblKembalian = new javax.swing.JLabel();
        summaryFieldLabel6 = new javax.swing.JLabel();
        chkLunas = new javax.swing.JCheckBox();
        payActions = new javax.swing.JPanel();
        btnHapusBaris = new javax.swing.JButton();
        btnResetKeranjang = new javax.swing.JButton();
        btnBayar = new javax.swing.JButton();
        tabRiwayat = new javax.swing.JPanel();
        tabRiwayatTitleArea = new javax.swing.JPanel();
        tabRiwayatTitle = new javax.swing.JLabel();
        tabRiwayatContent = new javax.swing.JPanel();
        histToolbar = new javax.swing.JPanel();
        btnRefreshRiwayat = new javax.swing.JButton();
        btnLihatStruk = new javax.swing.JButton();
        scrollTblRiwayat = new javax.swing.JScrollPane();
        tblRiwayat = new javax.swing.JTable();
        tabShift = new javax.swing.JPanel();
        tabShiftTitleArea = new javax.swing.JPanel();
        tabShiftTitle = new javax.swing.JLabel();
        shiftFormFields = new javax.swing.JPanel();
        shiftFormFieldLabel0 = new javax.swing.JLabel();
        lblStatusShift = new javax.swing.JLabel();
        shiftFormFieldLabel1 = new javax.swing.JLabel();
        txtModalAwal = new javax.swing.JTextField();
        shiftFormFieldLabel2 = new javax.swing.JLabel();
        lblMulaiShift = new javax.swing.JLabel();
        shiftFormFieldLabel3 = new javax.swing.JLabel();
        lblPenjualanTunai = new javax.swing.JLabel();
        shiftFormFieldLabel4 = new javax.swing.JLabel();
        lblSeharusnya = new javax.swing.JLabel();
        shiftFormFieldLabel5 = new javax.swing.JLabel();
        txtFisik = new javax.swing.JTextField();
        shiftFormFieldLabel6 = new javax.swing.JLabel();
        lblSelisih = new javax.swing.JLabel();
        shiftActions = new javax.swing.JPanel();
        btnBukaShift = new javax.swing.JButton();
        btnCekSelisih = new javax.swing.JButton();
        btnTutupShift = new javax.swing.JButton();
        tabSinkron = new javax.swing.JPanel();
        tabSinkronTitleArea = new javax.swing.JPanel();
        tabSinkronTitle = new javax.swing.JLabel();
        tabSinkronContent = new javax.swing.JPanel();
        syncCardsStats = new javax.swing.JPanel();
        syncCardsCard0 = new javax.swing.JPanel();
        syncCardsStatLabel0 = new javax.swing.JLabel();
        syncCardsStatValue0 = new javax.swing.JLabel();
        syncCardsCard1 = new javax.swing.JPanel();
        syncCardsStatLabel1 = new javax.swing.JLabel();
        syncCardsStatValue1 = new javax.swing.JLabel();
        syncCardsCard2 = new javax.swing.JPanel();
        syncCardsStatLabel2 = new javax.swing.JLabel();
        syncCardsStatValue2 = new javax.swing.JLabel();
        scrollTblSinkron = new javax.swing.JScrollPane();
        tblSinkron = new javax.swing.JTable();
        syncActions = new javax.swing.JPanel();
        btnPutus = new javax.swing.JButton();
        btnSambung = new javax.swing.JButton();
        btnKirim = new javax.swing.JButton();
        btnKirimUlang = new javax.swing.JButton();
        tabRetur = new javax.swing.JPanel();
        tabReturTitleArea = new javax.swing.JPanel();
        tabReturTitle = new javax.swing.JLabel();
        tabReturContent = new javax.swing.JPanel();
        returFormFields = new javax.swing.JPanel();
        returFormFieldLabel0 = new javax.swing.JLabel();
        txtReturNo = new javax.swing.JTextField();
        returFormFieldLabel1 = new javax.swing.JLabel();
        txtReturKode = new javax.swing.JTextField();
        returFormFieldLabel2 = new javax.swing.JLabel();
        txtReturQty = new javax.swing.JTextField();
        returFormFieldLabel3 = new javax.swing.JLabel();
        txtReturAlasan = new javax.swing.JTextField();
        returFormFieldLabel4 = new javax.swing.JLabel();
        cmbReturKondisi = new javax.swing.JComboBox();
        scrollTblReturKasir = new javax.swing.JScrollPane();
        tblReturKasir = new javax.swing.JTable();
        returAction = new javax.swing.JPanel();
        btnAjukanRetur = new javax.swing.JButton();
        appFooter = new javax.swing.JPanel();
        btnKeluar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sinar Mart POS - Kasir");

        rootPanel.setPreferredSize(new java.awt.Dimension(1180, 720));

        appHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 22, 15, 22));

        appBrand.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        appBrand.setText("SINAR MART POS");

        appActor.setText("Kasir");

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

        btnNavTransaksi.setText("Transaksi POS");
        btnNavTransaksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavTransaksiActionPerformed(evt);
            }
        });

        btnNavRiwayat.setText("Riwayat");
        btnNavRiwayat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavRiwayatActionPerformed(evt);
            }
        });

        btnNavShift.setText("Shift");
        btnNavShift.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavShiftActionPerformed(evt);
            }
        });

        btnNavSinkron.setText("Sinkronisasi");
        btnNavSinkron.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavSinkronActionPerformed(evt);
            }
        });

        btnNavRetur.setText("Retur");
        btnNavRetur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavReturActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout navPanelLayout = new javax.swing.GroupLayout(navPanel);
        navPanel.setLayout(navPanelLayout);
        navPanelLayout.setHorizontalGroup(
            navPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(navPanelLayout.createSequentialGroup()
                .addComponent(btnNavDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavRiwayat, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavShift, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavSinkron, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavRetur, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        navPanelLayout.setVerticalGroup(
            navPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnNavDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavRiwayat, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavShift, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavSinkron, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavRetur, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pageCards.setLayout(new java.awt.CardLayout());

        tabDashboardTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabDashboardTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabDashboardTitle.setText("Dashboard Kasir");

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

        kasirStats.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 0, 12, 0));

        kasirCard0.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        kasirStatLabel0.setText("TOTAL PENJUALAN");

        kasirStatValue0.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        kasirStatValue0.setText("Rp0");

        javax.swing.GroupLayout kasirCard0Layout = new javax.swing.GroupLayout(kasirCard0);
        kasirCard0.setLayout(kasirCard0Layout);
        kasirCard0Layout.setHorizontalGroup(
            kasirCard0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(kasirStatLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(kasirStatValue0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        kasirCard0Layout.setVerticalGroup(
            kasirCard0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kasirCard0Layout.createSequentialGroup()
                .addComponent(kasirStatLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(kasirStatValue0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        kasirCard1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        kasirStatLabel1.setText("JUMLAH TRANSAKSI");

        kasirStatValue1.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        kasirStatValue1.setText("0");

        javax.swing.GroupLayout kasirCard1Layout = new javax.swing.GroupLayout(kasirCard1);
        kasirCard1.setLayout(kasirCard1Layout);
        kasirCard1Layout.setHorizontalGroup(
            kasirCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(kasirStatLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(kasirStatValue1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        kasirCard1Layout.setVerticalGroup(
            kasirCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kasirCard1Layout.createSequentialGroup()
                .addComponent(kasirStatLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(kasirStatValue1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        kasirCard2.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        kasirStatLabel2.setText("ANTREAN OFFLINE");

        kasirStatValue2.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        kasirStatValue2.setText("0");

        javax.swing.GroupLayout kasirCard2Layout = new javax.swing.GroupLayout(kasirCard2);
        kasirCard2.setLayout(kasirCard2Layout);
        kasirCard2Layout.setHorizontalGroup(
            kasirCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(kasirStatLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(kasirStatValue2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        kasirCard2Layout.setVerticalGroup(
            kasirCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kasirCard2Layout.createSequentialGroup()
                .addComponent(kasirStatLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(kasirStatValue2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        kasirCard3.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        kasirStatLabel3.setText("SHIFT");

        kasirStatValue3.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        kasirStatValue3.setText("Tertutup");

        javax.swing.GroupLayout kasirCard3Layout = new javax.swing.GroupLayout(kasirCard3);
        kasirCard3.setLayout(kasirCard3Layout);
        kasirCard3Layout.setHorizontalGroup(
            kasirCard3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(kasirStatLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(kasirStatValue3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        kasirCard3Layout.setVerticalGroup(
            kasirCard3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kasirCard3Layout.createSequentialGroup()
                .addComponent(kasirStatLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(kasirStatValue3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout kasirStatsLayout = new javax.swing.GroupLayout(kasirStats);
        kasirStats.setLayout(kasirStatsLayout);
        kasirStatsLayout.setHorizontalGroup(
            kasirStatsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kasirStatsLayout.createSequentialGroup()
                .addComponent(kasirCard0, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(kasirCard1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(kasirCard2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(kasirCard3, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        kasirStatsLayout.setVerticalGroup(
            kasirStatsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(kasirCard0, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(kasirCard1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(kasirCard2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(kasirCard3, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        tblAktivitas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"TRX-CONTOH", "Tunai", "Rp113.050", "Terkirim"}
            },
            new String [] {
                "No. Transaksi", "Metode", "Total", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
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
            .addComponent(kasirStats, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblAktivitas, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabDashboardContentLayout.setVerticalGroup(
            tabDashboardContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabDashboardContentLayout.createSequentialGroup()
                .addComponent(kasirStats, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblAktivitas, 0, 333, Short.MAX_VALUE))
        );

        kasirDashAction.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnKeTransaksi.setText("Buka transaksi ");
        btnKeTransaksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeTransaksiActionPerformed(evt);
            }
        });

        btnKeShift.setText("Kelola shift");
        btnKeShift.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeShiftActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout kasirDashActionLayout = new javax.swing.GroupLayout(kasirDashAction);
        kasirDashAction.setLayout(kasirDashActionLayout);
        kasirDashActionLayout.setHorizontalGroup(
            kasirDashActionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kasirDashActionLayout.createSequentialGroup()
                .addComponent(btnKeTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnKeShift, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        kasirDashActionLayout.setVerticalGroup(
            kasirDashActionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnKeShift, javax.swing.GroupLayout.PREFERRED_SIZE, 56, Short.MAX_VALUE)
            .addComponent(btnKeTransaksi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout tabDashboardLayout = new javax.swing.GroupLayout(tabDashboard);
        tabDashboard.setLayout(tabDashboardLayout);
        tabDashboardLayout.setHorizontalGroup(
            tabDashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabDashboardTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tabDashboardContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(kasirDashAction, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabDashboardLayout.setVerticalGroup(
            tabDashboardLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabDashboardLayout.createSequentialGroup()
                .addComponent(tabDashboardTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(tabDashboardContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(kasirDashAction, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pageCards.add(tabDashboard, "DASHBOARD");

        tabTransaksiTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabTransaksiTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabTransaksiTitle.setText("Transaksi POS");

        javax.swing.GroupLayout tabTransaksiTitleAreaLayout = new javax.swing.GroupLayout(tabTransaksiTitleArea);
        tabTransaksiTitleArea.setLayout(tabTransaksiTitleAreaLayout);
        tabTransaksiTitleAreaLayout.setHorizontalGroup(
            tabTransaksiTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabTransaksiTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabTransaksiTitleAreaLayout.setVerticalGroup(
            tabTransaksiTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabTransaksiTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        transBody.setBorder(javax.swing.BorderFactory.createEmptyBorder(7, 10, 7, 10));

        transactionLeft.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));

        productTools.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        txtCariBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCariBarangActionPerformed(evt);
            }
        });

        btnCariBarang.setText("Cari Barang");
        btnCariBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariBarangActionPerformed(evt);
            }
        });

        cmbFilterKategori.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Semua kategori", "Sembako", "Minuman", "Makanan", "Perawatan", "Rumah Tangga" }));
        cmbFilterKategori.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbFilterKategoriActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout productToolsLayout = new javax.swing.GroupLayout(productTools);
        productTools.setLayout(productToolsLayout);
        productToolsLayout.setHorizontalGroup(
            productToolsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(productToolsLayout.createSequentialGroup()
                .addComponent(txtCariBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnCariBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(cmbFilterKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        productToolsLayout.setVerticalGroup(
            productToolsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(txtCariBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnCariBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(cmbFilterKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        tblProduk.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"BRG-001", "Beras 5 kg", "Rp68.000", "24"},
                {"BRG-002", "Minyak 1 L", "Rp18.000", "36"}
            },
            new String [] {
                "Kode", "Barang", "Harga", "Stok"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblProduk.setViewportView(tblProduk);

        addToCart.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        lblJumlahBeli.setText("Jumlah:");

        txtJumlahBeli.setText("1");
        txtJumlahBeli.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtJumlahBeliActionPerformed(evt);
            }
        });

        btnTambahKeranjang.setText("Tambah ke Keranjang");
        btnTambahKeranjang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahKeranjangActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout addToCartLayout = new javax.swing.GroupLayout(addToCart);
        addToCart.setLayout(addToCartLayout);
        addToCartLayout.setHorizontalGroup(
            addToCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(addToCartLayout.createSequentialGroup()
                .addComponent(lblJumlahBeli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(txtJumlahBeli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnTambahKeranjang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        addToCartLayout.setVerticalGroup(
            addToCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblJumlahBeli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(txtJumlahBeli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(addToCartLayout.createSequentialGroup()
                .addComponent(btnTambahKeranjang, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout transactionLeftLayout = new javax.swing.GroupLayout(transactionLeft);
        transactionLeft.setLayout(transactionLeftLayout);
        transactionLeftLayout.setHorizontalGroup(
            transactionLeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(productTools, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblProduk, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(addToCart, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        transactionLeftLayout.setVerticalGroup(
            transactionLeftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(transactionLeftLayout.createSequentialGroup()
                .addComponent(productTools, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblProduk, 0, 355, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(addToCart, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        transactionRight.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));

        lblKeranjangTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        lblKeranjangTitle.setText("KERANJANG BELANJA");

        tblKeranjang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"(belum ada barang)", "", "", ""}
            },
            new String [] {
                "Barang", "Qty", "Harga", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblKeranjang.setViewportView(tblKeranjang);

        summaryFields.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));

        summaryFieldLabel0.setText("Subtotal");

        lblSubtotal.setText("Rp0");

        summaryFieldLabel1.setText("Diskon 5% (> Rp100.000)");

        lblDiskon.setText("Rp0");

        summaryFieldLabel2.setText("TOTAL");

        lblTotal.setText("Rp0");

        summaryFieldLabel3.setText("Metode bayar");

        cmbMetode.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tunai", "QRIS", "Transfer" }));
        cmbMetode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbMetodeActionPerformed(evt);
            }
        });

        summaryFieldLabel4.setText("Uang diterima / bukti");

        txtNominal.setText("0");
        txtNominal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNominalActionPerformed(evt);
            }
        });

        summaryFieldLabel5.setText("Kembalian");

        lblKembalian.setText("Rp0");

        summaryFieldLabel6.setText("Konfirmasi non-tunai");

        chkLunas.setText("Bukti sudah diterima");
        chkLunas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkLunasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout summaryFieldsLayout = new javax.swing.GroupLayout(summaryFields);
        summaryFields.setLayout(summaryFieldsLayout);
        summaryFieldsLayout.setHorizontalGroup(
            summaryFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(summaryFieldsLayout.createSequentialGroup()
                .addGroup(summaryFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(summaryFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(summaryFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(summaryFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(summaryFieldLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(summaryFieldLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(summaryFieldLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(summaryFieldLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10)
                .addGroup(summaryFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblSubtotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblDiskon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbMetode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtNominal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblKembalian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(chkLunas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        summaryFieldsLayout.setVerticalGroup(
            summaryFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(summaryFieldsLayout.createSequentialGroup()
                .addGroup(summaryFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(summaryFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSubtotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(summaryFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(summaryFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblDiskon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(summaryFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(summaryFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(summaryFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(summaryFieldLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbMetode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(summaryFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(summaryFieldLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtNominal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(summaryFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(summaryFieldLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblKembalian, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(summaryFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(summaryFieldLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(chkLunas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        payActions.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnHapusBaris.setText("Hapus item");
        btnHapusBaris.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusBarisActionPerformed(evt);
            }
        });

        btnResetKeranjang.setText("Kosongkan");
        btnResetKeranjang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetKeranjangActionPerformed(evt);
            }
        });

        btnBayar.setText("PROSES PEMBAYARAN");
        btnBayar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBayarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout payActionsLayout = new javax.swing.GroupLayout(payActions);
        payActions.setLayout(payActionsLayout);
        payActionsLayout.setHorizontalGroup(
            payActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(payActionsLayout.createSequentialGroup()
                .addComponent(btnHapusBaris, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnResetKeranjang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        payActionsLayout.setVerticalGroup(
            payActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnHapusBaris, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnResetKeranjang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(payActionsLayout.createSequentialGroup()
                .addComponent(btnBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout summaryWrapperLayout = new javax.swing.GroupLayout(summaryWrapper);
        summaryWrapper.setLayout(summaryWrapperLayout);
        summaryWrapperLayout.setHorizontalGroup(
            summaryWrapperLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(summaryFields, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(payActions, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        summaryWrapperLayout.setVerticalGroup(
            summaryWrapperLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(summaryWrapperLayout.createSequentialGroup()
                .addComponent(summaryFields, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(payActions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout transactionRightLayout = new javax.swing.GroupLayout(transactionRight);
        transactionRight.setLayout(transactionRightLayout);
        transactionRightLayout.setHorizontalGroup(
            transactionRightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblKeranjangTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblKeranjang, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(summaryWrapper, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        transactionRightLayout.setVerticalGroup(
            transactionRightLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(transactionRightLayout.createSequentialGroup()
                .addComponent(lblKeranjangTitle)
                .addGap(7, 7, 7)
                .addComponent(scrollTblKeranjang, 0, 166, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(summaryWrapper, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout transBodyLayout = new javax.swing.GroupLayout(transBody);
        transBody.setLayout(transBodyLayout);
        transBodyLayout.setHorizontalGroup(
            transBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(transBodyLayout.createSequentialGroup()
                .addComponent(transactionLeft, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(transactionRight, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        transBodyLayout.setVerticalGroup(
            transBodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(transactionLeft, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(transactionRight, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout tabTransaksiLayout = new javax.swing.GroupLayout(tabTransaksi);
        tabTransaksi.setLayout(tabTransaksiLayout);
        tabTransaksiLayout.setHorizontalGroup(
            tabTransaksiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabTransaksiTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(transBody, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabTransaksiLayout.setVerticalGroup(
            tabTransaksiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabTransaksiLayout.createSequentialGroup()
                .addComponent(tabTransaksiTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(transBody, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pageCards.add(tabTransaksi, "TRANSAKSI");

        tabRiwayatTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabRiwayatTitle.setFont(new java.awt.Font("Dialog", 1, 16)); // NOI18N
        tabRiwayatTitle.setText("Riwayat Penjualan");

        javax.swing.GroupLayout tabRiwayatTitleAreaLayout = new javax.swing.GroupLayout(tabRiwayatTitleArea);
        tabRiwayatTitleArea.setLayout(tabRiwayatTitleAreaLayout);
        tabRiwayatTitleAreaLayout.setHorizontalGroup(
            tabRiwayatTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabRiwayatTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabRiwayatTitleAreaLayout.setVerticalGroup(
            tabRiwayatTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabRiwayatTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        histToolbar.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnRefreshRiwayat.setText("Perbarui riwayat");
        btnRefreshRiwayat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshRiwayatActionPerformed(evt);
            }
        });

        btnLihatStruk.setText("Lihat / Simpan struk .txt");
        btnLihatStruk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLihatStrukActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout histToolbarLayout = new javax.swing.GroupLayout(histToolbar);
        histToolbar.setLayout(histToolbarLayout);
        histToolbarLayout.setHorizontalGroup(
            histToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(histToolbarLayout.createSequentialGroup()
                .addComponent(btnRefreshRiwayat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnLihatStruk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        histToolbarLayout.setVerticalGroup(
            histToolbarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnRefreshRiwayat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnLihatStruk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        tblRiwayat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"TRX-yyyymmdd-0001", "-", "Tunai", "-", "-"}
            },
            new String [] {
                "Nomor transaksi", "Tanggal", "Metode", "Total", "Kirim"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblRiwayat.setViewportView(tblRiwayat);

        javax.swing.GroupLayout tabRiwayatContentLayout = new javax.swing.GroupLayout(tabRiwayatContent);
        tabRiwayatContent.setLayout(tabRiwayatContentLayout);
        tabRiwayatContentLayout.setHorizontalGroup(
            tabRiwayatContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(histToolbar, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblRiwayat, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabRiwayatContentLayout.setVerticalGroup(
            tabRiwayatContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabRiwayatContentLayout.createSequentialGroup()
                .addComponent(histToolbar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                .addComponent(scrollTblRiwayat, javax.swing.GroupLayout.PREFERRED_SIZE, 335, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(92, 92, 92))
        );

        javax.swing.GroupLayout tabRiwayatLayout = new javax.swing.GroupLayout(tabRiwayat);
        tabRiwayat.setLayout(tabRiwayatLayout);
        tabRiwayatLayout.setHorizontalGroup(
            tabRiwayatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabRiwayatTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tabRiwayatContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabRiwayatLayout.setVerticalGroup(
            tabRiwayatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabRiwayatLayout.createSequentialGroup()
                .addComponent(tabRiwayatTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(tabRiwayatContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pageCards.add(tabRiwayat, "RIWAYAT");

        tabShiftTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabShiftTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabShiftTitle.setText("Buka / Tutup Shift");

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

        shiftFormFields.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));

        shiftFormFieldLabel0.setText("Status shift");

        lblStatusShift.setText("Belum buka");

        shiftFormFieldLabel1.setText("Modal awal (Rp)");

        txtModalAwal.setText("200000");
        txtModalAwal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtModalAwalActionPerformed(evt);
            }
        });

        shiftFormFieldLabel2.setText("Mulai shift");

        lblMulaiShift.setText("-");

        shiftFormFieldLabel3.setText("Penjualan tunai");

        lblPenjualanTunai.setText("Rp0");

        shiftFormFieldLabel4.setText("Uang seharusnya");

        lblSeharusnya.setText("Rp0");

        shiftFormFieldLabel5.setText("Uang fisik (Rp)");

        txtFisik.setText("0");
        txtFisik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFisikActionPerformed(evt);
            }
        });

        shiftFormFieldLabel6.setText("Selisih");

        lblSelisih.setText("Rp0");

        javax.swing.GroupLayout shiftFormFieldsLayout = new javax.swing.GroupLayout(shiftFormFields);
        shiftFormFields.setLayout(shiftFormFieldsLayout);
        shiftFormFieldsLayout.setHorizontalGroup(
            shiftFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shiftFormFieldsLayout.createSequentialGroup()
                .addGroup(shiftFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(shiftFormFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(shiftFormFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(shiftFormFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(shiftFormFieldLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(shiftFormFieldLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(shiftFormFieldLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(shiftFormFieldLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10)
                .addGroup(shiftFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblStatusShift, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtModalAwal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblMulaiShift, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblPenjualanTunai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSeharusnya, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtFisik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSelisih, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        shiftFormFieldsLayout.setVerticalGroup(
            shiftFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shiftFormFieldsLayout.createSequentialGroup()
                .addGroup(shiftFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(shiftFormFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblStatusShift, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(shiftFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(shiftFormFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtModalAwal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(shiftFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(shiftFormFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblMulaiShift, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(shiftFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(shiftFormFieldLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblPenjualanTunai, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(shiftFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(shiftFormFieldLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSeharusnya, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(shiftFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(shiftFormFieldLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtFisik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(shiftFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(shiftFormFieldLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblSelisih, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        shiftActions.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnBukaShift.setText("BUKA SHIFT");
        btnBukaShift.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBukaShiftActionPerformed(evt);
            }
        });

        btnCekSelisih.setText("Hitung selisih");
        btnCekSelisih.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCekSelisihActionPerformed(evt);
            }
        });

        btnTutupShift.setText("TUTUP SHIFT");
        btnTutupShift.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTutupShiftActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout shiftActionsLayout = new javax.swing.GroupLayout(shiftActions);
        shiftActions.setLayout(shiftActionsLayout);
        shiftActionsLayout.setHorizontalGroup(
            shiftActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(shiftActionsLayout.createSequentialGroup()
                .addComponent(btnBukaShift, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnCekSelisih, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnTutupShift, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        shiftActionsLayout.setVerticalGroup(
            shiftActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnCekSelisih, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnTutupShift, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(shiftActionsLayout.createSequentialGroup()
                .addComponent(btnBukaShift, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tabShiftLayout = new javax.swing.GroupLayout(tabShift);
        tabShift.setLayout(tabShiftLayout);
        tabShiftLayout.setHorizontalGroup(
            tabShiftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabShiftTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(shiftFormFields, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(shiftActions, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabShiftLayout.setVerticalGroup(
            tabShiftLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabShiftLayout.createSequentialGroup()
                .addComponent(tabShiftTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(shiftFormFields, 0, 205, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(shiftActions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pageCards.add(tabShift, "SHIFT");

        tabSinkronTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabSinkronTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabSinkronTitle.setText("Online / Offline");

        javax.swing.GroupLayout tabSinkronTitleAreaLayout = new javax.swing.GroupLayout(tabSinkronTitleArea);
        tabSinkronTitleArea.setLayout(tabSinkronTitleAreaLayout);
        tabSinkronTitleAreaLayout.setHorizontalGroup(
            tabSinkronTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabSinkronTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabSinkronTitleAreaLayout.setVerticalGroup(
            tabSinkronTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabSinkronTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        syncCardsStats.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 0, 12, 0));

        syncCardsCard0.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        syncCardsStatLabel0.setText("KONEKSI");

        syncCardsStatValue0.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        syncCardsStatValue0.setText("ONLINE");

        javax.swing.GroupLayout syncCardsCard0Layout = new javax.swing.GroupLayout(syncCardsCard0);
        syncCardsCard0.setLayout(syncCardsCard0Layout);
        syncCardsCard0Layout.setHorizontalGroup(
            syncCardsCard0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(syncCardsStatLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(syncCardsStatValue0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        syncCardsCard0Layout.setVerticalGroup(
            syncCardsCard0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(syncCardsCard0Layout.createSequentialGroup()
                .addComponent(syncCardsStatLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(syncCardsStatValue0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        syncCardsCard1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        syncCardsStatLabel1.setText("MENUNGGU KIRIM");

        syncCardsStatValue1.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        syncCardsStatValue1.setText("0");

        javax.swing.GroupLayout syncCardsCard1Layout = new javax.swing.GroupLayout(syncCardsCard1);
        syncCardsCard1.setLayout(syncCardsCard1Layout);
        syncCardsCard1Layout.setHorizontalGroup(
            syncCardsCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(syncCardsStatLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(syncCardsStatValue1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        syncCardsCard1Layout.setVerticalGroup(
            syncCardsCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(syncCardsCard1Layout.createSequentialGroup()
                .addComponent(syncCardsStatLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(syncCardsStatValue1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        syncCardsCard2.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        syncCardsStatLabel2.setText("TERCATAT SERVER");

        syncCardsStatValue2.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        syncCardsStatValue2.setText("0");

        javax.swing.GroupLayout syncCardsCard2Layout = new javax.swing.GroupLayout(syncCardsCard2);
        syncCardsCard2.setLayout(syncCardsCard2Layout);
        syncCardsCard2Layout.setHorizontalGroup(
            syncCardsCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(syncCardsStatLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(syncCardsStatValue2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        syncCardsCard2Layout.setVerticalGroup(
            syncCardsCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(syncCardsCard2Layout.createSequentialGroup()
                .addComponent(syncCardsStatLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(syncCardsStatValue2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout syncCardsStatsLayout = new javax.swing.GroupLayout(syncCardsStats);
        syncCardsStats.setLayout(syncCardsStatsLayout);
        syncCardsStatsLayout.setHorizontalGroup(
            syncCardsStatsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(syncCardsStatsLayout.createSequentialGroup()
                .addComponent(syncCardsCard0, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(syncCardsCard1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(syncCardsCard2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        syncCardsStatsLayout.setVerticalGroup(
            syncCardsStatsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(syncCardsCard0, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(syncCardsCard1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(syncCardsCard2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        tblSinkron.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"Belum ada", "-", "Menunggu kirim", "0"}
            },
            new String [] {
                "No Transaksi", "Kunci unik", "Status lokal", "Server"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblSinkron.setViewportView(tblSinkron);

        javax.swing.GroupLayout tabSinkronContentLayout = new javax.swing.GroupLayout(tabSinkronContent);
        tabSinkronContent.setLayout(tabSinkronContentLayout);
        tabSinkronContentLayout.setHorizontalGroup(
            tabSinkronContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(syncCardsStats, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblSinkron, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabSinkronContentLayout.setVerticalGroup(
            tabSinkronContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabSinkronContentLayout.createSequentialGroup()
                .addComponent(syncCardsStats, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblSinkron, 0, 343, Short.MAX_VALUE))
        );

        syncActions.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnPutus.setText("Simulasi OFFLINE");
        btnPutus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPutusActionPerformed(evt);
            }
        });

        btnSambung.setText("Sambungkan ONLINE");
        btnSambung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSambungActionPerformed(evt);
            }
        });

        btnKirim.setText("Kirim antrean");
        btnKirim.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKirimActionPerformed(evt);
            }
        });

        btnKirimUlang.setText("Uji kirim duplikat");
        btnKirimUlang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKirimUlangActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout syncActionsLayout = new javax.swing.GroupLayout(syncActions);
        syncActions.setLayout(syncActionsLayout);
        syncActionsLayout.setHorizontalGroup(
            syncActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(syncActionsLayout.createSequentialGroup()
                .addComponent(btnPutus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnSambung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnKirim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnKirimUlang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        syncActionsLayout.setVerticalGroup(
            syncActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnSambung, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnKirim, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnKirimUlang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(syncActionsLayout.createSequentialGroup()
                .addComponent(btnPutus, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tabSinkronLayout = new javax.swing.GroupLayout(tabSinkron);
        tabSinkron.setLayout(tabSinkronLayout);
        tabSinkronLayout.setHorizontalGroup(
            tabSinkronLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabSinkronTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tabSinkronContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(syncActions, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabSinkronLayout.setVerticalGroup(
            tabSinkronLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabSinkronLayout.createSequentialGroup()
                .addComponent(tabSinkronTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(tabSinkronContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(syncActions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pageCards.add(tabSinkron, "SINKRON");

        tabReturTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabReturTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabReturTitle.setText("Pengajuan Retur");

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

        returFormFields.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));

        returFormFieldLabel0.setText("Nomor transaksi");

        txtReturNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtReturNoActionPerformed(evt);
            }
        });

        returFormFieldLabel1.setText("Kode barang");

        txtReturKode.setText("BRG-003");
        txtReturKode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtReturKodeActionPerformed(evt);
            }
        });

        returFormFieldLabel2.setText("Jumlah");

        txtReturQty.setText("1");
        txtReturQty.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtReturQtyActionPerformed(evt);
            }
        });

        returFormFieldLabel3.setText("Alasan retur");

        txtReturAlasan.setText("Rusak / bocor");
        txtReturAlasan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtReturAlasanActionPerformed(evt);
            }
        });

        returFormFieldLabel4.setText("Kondisi");

        cmbReturKondisi.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Tidak layak jual", "Layak jual kembali" }));
        cmbReturKondisi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbReturKondisiActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout returFormFieldsLayout = new javax.swing.GroupLayout(returFormFields);
        returFormFields.setLayout(returFormFieldsLayout);
        returFormFieldsLayout.setHorizontalGroup(
            returFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(returFormFieldsLayout.createSequentialGroup()
                .addGroup(returFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(returFormFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(returFormFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(returFormFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(returFormFieldLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(returFormFieldLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10)
                .addGroup(returFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtReturNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtReturKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtReturQty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtReturAlasan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbReturKondisi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        returFormFieldsLayout.setVerticalGroup(
            returFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(returFormFieldsLayout.createSequentialGroup()
                .addGroup(returFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(returFormFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtReturNo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(returFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(returFormFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtReturKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(returFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(returFormFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtReturQty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(returFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(returFormFieldLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtReturAlasan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(returFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(returFormFieldLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbReturKondisi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        tblReturKasir.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"RTR-001", "TRX-DEMO-0007", "Teh Botol", "1", "Menunggu"}
            },
            new String [] {
                "Kode retur", "Nomor transaksi", "Barang", "Jumlah", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblReturKasir.setViewportView(tblReturKasir);

        javax.swing.GroupLayout tabReturContentLayout = new javax.swing.GroupLayout(tabReturContent);
        tabReturContent.setLayout(tabReturContentLayout);
        tabReturContentLayout.setHorizontalGroup(
            tabReturContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(returFormFields, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblReturKasir, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabReturContentLayout.setVerticalGroup(
            tabReturContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabReturContentLayout.createSequentialGroup()
                .addComponent(returFormFields, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblReturKasir, 0, 265, Short.MAX_VALUE))
        );

        returAction.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnAjukanRetur.setText("Kirim pengajuan retur");
        btnAjukanRetur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAjukanReturActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout returActionLayout = new javax.swing.GroupLayout(returAction);
        returAction.setLayout(returActionLayout);
        returActionLayout.setHorizontalGroup(
            returActionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnAjukanRetur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        returActionLayout.setVerticalGroup(
            returActionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(returActionLayout.createSequentialGroup()
                .addComponent(btnAjukanRetur, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tabReturLayout = new javax.swing.GroupLayout(tabRetur);
        tabRetur.setLayout(tabReturLayout);
        tabReturLayout.setHorizontalGroup(
            tabReturLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabReturTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tabReturContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(returAction, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabReturLayout.setVerticalGroup(
            tabReturLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabReturLayout.createSequentialGroup()
                .addComponent(tabReturTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(tabReturContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(returAction, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pageCards.add(tabRetur, "RETUR");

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

    private final Map<String,Integer> cart=new LinkedHashMap<>();
    private Transaksi lastSale;
    private void initializeUI() {
        cmbMetode.setSelectedIndex(0);
        txtCariBarang.setToolTipText("Kode atau nama barang");
        refreshAll();
    }
    private void refreshAll(){
        refreshProducts();refreshCart();refreshHistory();refreshSync();refreshReturns();refreshShift();
    }

    private void refreshProducts() {
        java.util.List<Object[]> rows=new ArrayList<>();
        String search=txtCariBarang.getText().trim().toLowerCase(java.util.Locale.ROOT);
        String category=(String)cmbFilterKategori.getSelectedItem();
        for(Barang b:db.daftarBarang()){
            if(!b.isAktif())continue;
            if(!"Semua kategori".equals(category)&&!b.getKategori().equals(category))continue;
            if(!b.getNama().toLowerCase(java.util.Locale.ROOT).contains(search)&&!b.getKode().toLowerCase(java.util.Locale.ROOT).contains(search))continue;
            rows.add(new Object[]{b.getKode(),b.getNama(),money(b.getHargaJual()),b.getStok()});
        }
        tblProduk.setModel(model(rows.toArray(new Object[0][]),"Kode","Barang","Harga","Stok"));
    }
    private void addProduct(){
        try{
            int selected=tblProduk.getSelectedRow();if(selected<0)throw new IllegalArgumentException("Pilih produk di tabel dahulu.");
            String kode=tblProduk.getValueAt(selected,0).toString();int jumlah=qty(txtJumlahBeli.getText(),"Jumlah");
            Barang b=db.cariBarang(kode);
            if(jumlah<1 || jumlah+cart.getOrDefault(kode,0)>b.getStok())throw new IllegalArgumentException("Jumlah melebihi stok barang.");
            cart.merge(kode,jumlah,Integer::sum);refreshCart();
        }catch(Exception e){error(e);}
    }
    private void deleteProduct(){int selected=tblKeranjang.getSelectedRow();if(selected>=0){String kode=new ArrayList<>(cart.keySet()).get(selected);cart.remove(kode);refreshCart();}}
    private long subtotal(){long total=0;for(var entry:cart.entrySet()){Barang b=db.cariBarang(entry.getKey());total+=b.getHargaJual()*entry.getValue();}return total;}
    private void refreshCart(){
        java.util.List<Object[]> rows=new ArrayList<>();
        for(var entry:cart.entrySet()) {Barang b=db.cariBarang(entry.getKey());rows.add(new Object[]{b.getNama(),entry.getValue(),money(b.getHargaJual()),money(b.getHargaJual()*entry.getValue())});}
        tblKeranjang.setModel(model(rows.toArray(new Object[0][]),"Barang","Qty","Harga","Subtotal"));
        long sub=subtotal(),disc=sub>100000?sub*5/100:0,total=sub-disc;
        lblSubtotal.setText(money(sub));lblDiskon.setText("- "+money(disc));lblTotal.setText(money(total));
        if(cmbMetode.getSelectedIndex()==0){
            try{lblKembalian.setText(money(Math.max(0,number(txtNominal.getText(),"Uang")-total)));}catch(Exception e){lblKembalian.setText("Rp0");}
        }else{lblKembalian.setText("Rp0");}
    }
    private void pay(){
        try{
            long total=subtotal()-(subtotal()>100000?subtotal()*5/100:0);
            Pembayaran pemb=cmbMetode.getSelectedIndex()==0?new PembayaranTunai(number(txtNominal.getText(),"Tunai")):
                new PembayaranNonTunai((String)cmbMetode.getSelectedItem(),total,chkLunas.isSelected());
            Transaksi t=db.bayar(cart,pemb);lastSale=t;cart.clear();refreshAll();
            info("Pembayaran berhasil. No: "+t.getNomor()+"\nKembalian: "+money(t.getKembalian()));
            receipt(t);
        }catch(Exception e){error(e);}
    }
    private void refreshHistory(){
        java.util.List<Object[]> rows=new ArrayList<>();
        for(Transaksi t:db.daftarTransaksi())rows.add(new Object[]{t.getNomor(),t.getWaktu().toString().replace('T',' '),t.getMetode(),money(t.getTotal()),t.getStatusKirim()});
        tblRiwayat.setModel(model(rows.toArray(new Object[0][]),"Nomor transaksi","Tanggal","Metode","Total","Kirim"));
        java.util.List<Object[]> brief=new ArrayList<>();
        for(Transaksi t:db.daftarTransaksi())brief.add(new Object[]{t.getNomor(),t.getMetode(),money(t.getTotal()),t.getStatusKirim()});
        tblAktivitas.setModel(model(brief.toArray(new Object[0][]),"No. Transaksi","Metode","Total","Status"));
        kasirStatValue0.setText(money(db.omzet()));kasirStatValue1.setText(""+rows.size());kasirStatValue2.setText(""+db.jumlahMenunggu());
    }
    private void receiptSelected(){
        int index=tblRiwayat.getSelectedRow();if(index<0){if(lastSale!=null)receipt(lastSale);else info("Pilih transaksi pada tabel riwayat.");return;}
        String no=tblRiwayat.getValueAt(index,0).toString();for(Transaksi t:db.daftarTransaksi())if(t.getNomor().equals(no)){receipt(t);return;}
    }
    private void receipt(Transaksi t){
        JTextArea area=new JTextArea(new Struk().buat(t),26,43);area.setEditable(false);area.setFont(new Font("Monospaced",Font.PLAIN,12));
        Object[] choices={"Simpan .txt","Tutup"};
        int result=JOptionPane.showOptionDialog(this,new JScrollPane(area),"Pratinjau Struk "+t.getNomor(),JOptionPane.DEFAULT_OPTION,JOptionPane.PLAIN_MESSAGE,null,choices,choices[1]);
        if(result==0){JFileChooser choose=new JFileChooser();choose.setSelectedFile(new File(t.getNomor()+".txt"));
            if(choose.showSaveDialog(this)==JFileChooser.APPROVE_OPTION){try{
                Files.writeString(choose.getSelectedFile().toPath(),new Struk().buat(t),StandardCharsets.UTF_8);
                t.tandaiStrukDisimpan();info("Struk berhasil disimpan.");
            }catch(Exception e){error(e);}}
        }
    }
    private void refreshShift(){
        Shift s=db.getShift();boolean active=s!=null&&s.isTerbuka();
        lblStatusShift.setText(s==null?"Belum buka":active?"Sedang terbuka":"Sudah tutup");
        lblMulaiShift.setText(s==null?"-":s.getMulai().toString().replace('T',' '));
        lblPenjualanTunai.setText(money(s==null?0:s.getPenjualanTunai()));
        lblSeharusnya.setText(money(s==null?0:s.seharusnya()));
        lblSelisih.setText(money(s==null?0:s.getSelisih()));
        kasirStatValue3.setText(s==null?"Belum buka":active?"Aktif":"Tutup");
    }
    private void openShift(){try{db.bukaShift(number(txtModalAwal.getText(),"Modal awal"));info("Shift dibuka.");refreshAll();}catch(Exception e){error(e);}}
    private void checkShift(){try{Shift s=db.getShift();if(s==null)throw new IllegalArgumentException("Belum ada shift.");lblSelisih.setText(money(number(txtFisik.getText(),"Uang fisik")-s.seharusnya()));}catch(Exception e){error(e);}}
    private void closeShift(){try{db.tutupShift(number(txtFisik.getText(),"Uang fisik"));info("Shift ditutup dan terkunci.");refreshAll();}catch(Exception e){error(e);}}
    private void refreshSync(){
        syncCardsStatValue0.setText(db.isOnline()?"ONLINE":"OFFLINE");
        syncCardsStatValue1.setText(""+db.jumlahMenunggu());syncCardsStatValue2.setText(""+db.jumlahServer());
        java.util.List<Object[]> rows=new ArrayList<>();
        for(Transaksi t:db.daftarTransaksi())rows.add(new Object[]{t.getNomor(),t.getKunciUnik(),t.getStatusKirim(),db.jumlahServer()});
        tblSinkron.setModel(model(rows.toArray(new Object[0][]),"No Transaksi","Kunci unik","Status lokal","Server"));
    }
    private void resend(){
        try{int row=tblSinkron.getSelectedRow();if(row<0)throw new IllegalArgumentException("Pilih transaksi pada tabel sinkronisasi.");
            String no=tblSinkron.getValueAt(row,0).toString();
            for(Transaksi t:db.daftarTransaksi())if(t.getNomor().equals(no)){
                int before=db.jumlahServer();boolean first=db.kirimUlang(t);int after=db.jumlahServer();
                info("Pengiriman menggunakan UUID yang sama.\n"+(first?"Kiriman diterima.":"Kiriman duplikat diabaikan.")+"\nJumlah server: "+before+" -> "+after);refreshAll();return;}
        }catch(Exception e){error(e);}
    }
    private void refreshReturns(){
        java.util.List<Object[]> rows=new ArrayList<>();for(DemoStore.Retur r:db.daftarRetur())rows.add(new Object[]{r.id,r.nomorTransaksi,r.namaBarang,r.jumlah,r.status});
        tblReturKasir.setModel(model(rows.toArray(new Object[0][]),"Kode retur","Nomor transaksi","Barang","Jumlah","Status"));
    }
    private void requestReturn(){
        try{
            String tindakan=(String)JOptionPane.showInputDialog(this,"Pilih tindakan retur:","Pengajuan Retur",JOptionPane.QUESTION_MESSAGE,
                null,new String[]{"uang_kembali","tukar_barang"},"uang_kembali");
            if(tindakan==null)return;
            db.buatRetur(txtReturNo.getText().trim(),txtReturKode.getText().trim(),qty(txtReturQty.getText(),"Jumlah"),
                txtReturAlasan.getText().trim(),cmbReturKondisi.getSelectedIndex()==1,tindakan);
            info("Retur diajukan, menunggu persetujuan Pemilik.");refreshReturns();
        }catch(Exception e){error(e);}
    }

    private void tampilkanHalaman(String kartu) {
        java.awt.CardLayout pengatur = (java.awt.CardLayout) pageCards.getLayout();
        pengatur.show(pageCards, kartu);
    }

    private void btnNavDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavDashboardActionPerformed
        tampilkanHalaman("DASHBOARD");
    }//GEN-LAST:event_btnNavDashboardActionPerformed

    private void btnNavTransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavTransaksiActionPerformed
        tampilkanHalaman("TRANSAKSI");
    }//GEN-LAST:event_btnNavTransaksiActionPerformed

    private void btnNavRiwayatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavRiwayatActionPerformed
        tampilkanHalaman("RIWAYAT");
    }//GEN-LAST:event_btnNavRiwayatActionPerformed

    private void btnNavShiftActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavShiftActionPerformed
        tampilkanHalaman("SHIFT");
    }//GEN-LAST:event_btnNavShiftActionPerformed

    private void btnNavSinkronActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavSinkronActionPerformed
        tampilkanHalaman("SINKRON");
    }//GEN-LAST:event_btnNavSinkronActionPerformed

    private void btnNavReturActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavReturActionPerformed
        tampilkanHalaman("RETUR");
    }//GEN-LAST:event_btnNavReturActionPerformed

    // Action events managed by GUI Builder. Double-click JButton in Design to edit handlers.
    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        logout();
    }//GEN-LAST:event_btnKeluarActionPerformed

    private void btnKeTransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeTransaksiActionPerformed
        tampilkanHalaman("TRANSAKSI");
    }//GEN-LAST:event_btnKeTransaksiActionPerformed

    private void btnKeShiftActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeShiftActionPerformed
        tampilkanHalaman("SHIFT");
    }//GEN-LAST:event_btnKeShiftActionPerformed

    private void btnCariBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariBarangActionPerformed
        refreshProducts();
    }//GEN-LAST:event_btnCariBarangActionPerformed

    private void cmbFilterKategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFilterKategoriActionPerformed
        refreshProducts();
    }//GEN-LAST:event_cmbFilterKategoriActionPerformed

    private void txtCariBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCariBarangActionPerformed
        refreshProducts();
    }//GEN-LAST:event_txtCariBarangActionPerformed

    private void btnTambahKeranjangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahKeranjangActionPerformed
        addProduct();
    }//GEN-LAST:event_btnTambahKeranjangActionPerformed

    private void btnHapusBarisActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusBarisActionPerformed
        deleteProduct();
    }//GEN-LAST:event_btnHapusBarisActionPerformed

    private void btnResetKeranjangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetKeranjangActionPerformed
        {cart.clear();refreshCart();}
    }//GEN-LAST:event_btnResetKeranjangActionPerformed

    private void btnBayarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBayarActionPerformed
        pay();
    }//GEN-LAST:event_btnBayarActionPerformed

    private void btnRefreshRiwayatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshRiwayatActionPerformed
        refreshAll();
    }//GEN-LAST:event_btnRefreshRiwayatActionPerformed

    private void btnLihatStrukActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLihatStrukActionPerformed
        receiptSelected();
    }//GEN-LAST:event_btnLihatStrukActionPerformed

    private void btnBukaShiftActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBukaShiftActionPerformed
        openShift();
    }//GEN-LAST:event_btnBukaShiftActionPerformed

    private void btnCekSelisihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCekSelisihActionPerformed
        checkShift();
    }//GEN-LAST:event_btnCekSelisihActionPerformed

    private void btnTutupShiftActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTutupShiftActionPerformed
        closeShift();
    }//GEN-LAST:event_btnTutupShiftActionPerformed

    private void btnPutusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPutusActionPerformed
        {db.setOnline(false);refreshAll();}
    }//GEN-LAST:event_btnPutusActionPerformed

    private void btnSambungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSambungActionPerformed
        try {
        db.setOnline(true);
        refreshAll();

        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Tombol Sambungkan ONLINE dijalankan.\n"
            + "Koneksi database: "
            + (Koneksi.Koneksi.ping() ? "TERHUBUNG" : "GAGAL")
        );

    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(
            this,
            "Gagal menyambungkan ONLINE:\n" + e.getMessage(),
            "Kesalahan",
            javax.swing.JOptionPane.ERROR_MESSAGE
        );
    }
    }//GEN-LAST:event_btnSambungActionPerformed

    private void btnKirimActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKirimActionPerformed
        {try{info("Jumlah terkirim: "+db.sinkronSekarang());refreshAll();}catch(Exception x){error(x);}}
    }//GEN-LAST:event_btnKirimActionPerformed

    private void btnKirimUlangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKirimUlangActionPerformed
        resend();
    }//GEN-LAST:event_btnKirimUlangActionPerformed

    private void btnAjukanReturActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjukanReturActionPerformed
        requestReturn();
    }//GEN-LAST:event_btnAjukanReturActionPerformed

    private void cmbMetodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbMetodeActionPerformed
        {chkLunas.setEnabled(cmbMetode.getSelectedIndex()!=0);}
    }//GEN-LAST:event_cmbMetodeActionPerformed


    // Additional events available directly from the GUI Builder (Design > Source).
    private void txtJumlahBeliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtJumlahBeliActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtJumlahBeliActionPerformed

    private void txtNominalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNominalActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtNominalActionPerformed

    private void chkLunasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkLunasActionPerformed
        // Pilihan siap dikembangkan untuk kebutuhan validasi berikutnya.
    }//GEN-LAST:event_chkLunasActionPerformed

    private void txtModalAwalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtModalAwalActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtModalAwalActionPerformed

    private void txtFisikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFisikActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtFisikActionPerformed

    private void txtReturNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtReturNoActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtReturNoActionPerformed

    private void txtReturKodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtReturKodeActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtReturKodeActionPerformed

    private void txtReturQtyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtReturQtyActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtReturQtyActionPerformed

    private void txtReturAlasanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtReturAlasanActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtReturAlasanActionPerformed

    private void cmbReturKondisiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbReturKondisiActionPerformed
        // Pilihan siap dikembangkan untuk kebutuhan validasi berikutnya.
    }//GEN-LAST:event_cmbReturKondisiActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel addToCart;
    private javax.swing.JLabel appActor;
    private javax.swing.JLabel appBrand;
    private javax.swing.JPanel appFooter;
    private javax.swing.JPanel appHeader;
    private javax.swing.JButton btnAjukanRetur;
    private javax.swing.JButton btnBayar;
    private javax.swing.JButton btnBukaShift;
    private javax.swing.JButton btnCariBarang;
    private javax.swing.JButton btnCekSelisih;
    private javax.swing.JButton btnHapusBaris;
    private javax.swing.JButton btnKeShift;
    private javax.swing.JButton btnKeTransaksi;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnKirim;
    private javax.swing.JButton btnKirimUlang;
    private javax.swing.JButton btnLihatStruk;
    private javax.swing.JButton btnNavDashboard;
    private javax.swing.JButton btnNavRetur;
    private javax.swing.JButton btnNavRiwayat;
    private javax.swing.JButton btnNavShift;
    private javax.swing.JButton btnNavSinkron;
    private javax.swing.JButton btnNavTransaksi;
    private javax.swing.JButton btnPutus;
    private javax.swing.JButton btnRefreshRiwayat;
    private javax.swing.JButton btnResetKeranjang;
    private javax.swing.JButton btnSambung;
    private javax.swing.JButton btnTambahKeranjang;
    private javax.swing.JButton btnTutupShift;
    private javax.swing.JCheckBox chkLunas;
    private javax.swing.JComboBox cmbFilterKategori;
    private javax.swing.JComboBox cmbMetode;
    private javax.swing.JComboBox cmbReturKondisi;
    private javax.swing.JPanel histToolbar;
    private javax.swing.JPanel kasirCard0;
    private javax.swing.JPanel kasirCard1;
    private javax.swing.JPanel kasirCard2;
    private javax.swing.JPanel kasirCard3;
    private javax.swing.JPanel kasirDashAction;
    private javax.swing.JLabel kasirStatLabel0;
    private javax.swing.JLabel kasirStatLabel1;
    private javax.swing.JLabel kasirStatLabel2;
    private javax.swing.JLabel kasirStatLabel3;
    private javax.swing.JLabel kasirStatValue0;
    private javax.swing.JLabel kasirStatValue1;
    private javax.swing.JLabel kasirStatValue2;
    private javax.swing.JLabel kasirStatValue3;
    private javax.swing.JPanel kasirStats;
    private javax.swing.JLabel lblDiskon;
    private javax.swing.JLabel lblJumlahBeli;
    private javax.swing.JLabel lblKembalian;
    private javax.swing.JLabel lblKeranjangTitle;
    private javax.swing.JLabel lblMulaiShift;
    private javax.swing.JLabel lblPenjualanTunai;
    private javax.swing.JLabel lblSeharusnya;
    private javax.swing.JLabel lblSelisih;
    private javax.swing.JLabel lblStatusShift;
    private javax.swing.JLabel lblSubtotal;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JPanel navPanel;
    private javax.swing.JPanel pageCards;
    private javax.swing.JPanel payActions;
    private javax.swing.JPanel productTools;
    private javax.swing.JPanel returAction;
    private javax.swing.JLabel returFormFieldLabel0;
    private javax.swing.JLabel returFormFieldLabel1;
    private javax.swing.JLabel returFormFieldLabel2;
    private javax.swing.JLabel returFormFieldLabel3;
    private javax.swing.JLabel returFormFieldLabel4;
    private javax.swing.JPanel returFormFields;
    private javax.swing.JPanel rootPanel;
    private javax.swing.JScrollPane scrollTblAktivitas;
    private javax.swing.JScrollPane scrollTblKeranjang;
    private javax.swing.JScrollPane scrollTblProduk;
    private javax.swing.JScrollPane scrollTblReturKasir;
    private javax.swing.JScrollPane scrollTblRiwayat;
    private javax.swing.JScrollPane scrollTblSinkron;
    private javax.swing.JPanel shiftActions;
    private javax.swing.JLabel shiftFormFieldLabel0;
    private javax.swing.JLabel shiftFormFieldLabel1;
    private javax.swing.JLabel shiftFormFieldLabel2;
    private javax.swing.JLabel shiftFormFieldLabel3;
    private javax.swing.JLabel shiftFormFieldLabel4;
    private javax.swing.JLabel shiftFormFieldLabel5;
    private javax.swing.JLabel shiftFormFieldLabel6;
    private javax.swing.JPanel shiftFormFields;
    private javax.swing.JLabel summaryFieldLabel0;
    private javax.swing.JLabel summaryFieldLabel1;
    private javax.swing.JLabel summaryFieldLabel2;
    private javax.swing.JLabel summaryFieldLabel3;
    private javax.swing.JLabel summaryFieldLabel4;
    private javax.swing.JLabel summaryFieldLabel5;
    private javax.swing.JLabel summaryFieldLabel6;
    private javax.swing.JPanel summaryFields;
    private javax.swing.JPanel summaryWrapper;
    private javax.swing.JPanel syncActions;
    private javax.swing.JPanel syncCardsCard0;
    private javax.swing.JPanel syncCardsCard1;
    private javax.swing.JPanel syncCardsCard2;
    private javax.swing.JLabel syncCardsStatLabel0;
    private javax.swing.JLabel syncCardsStatLabel1;
    private javax.swing.JLabel syncCardsStatLabel2;
    private javax.swing.JLabel syncCardsStatValue0;
    private javax.swing.JLabel syncCardsStatValue1;
    private javax.swing.JLabel syncCardsStatValue2;
    private javax.swing.JPanel syncCardsStats;
    private javax.swing.JPanel tabDashboard;
    private javax.swing.JPanel tabDashboardContent;
    private javax.swing.JLabel tabDashboardTitle;
    private javax.swing.JPanel tabDashboardTitleArea;
    private javax.swing.JPanel tabRetur;
    private javax.swing.JPanel tabReturContent;
    private javax.swing.JLabel tabReturTitle;
    private javax.swing.JPanel tabReturTitleArea;
    private javax.swing.JPanel tabRiwayat;
    private javax.swing.JPanel tabRiwayatContent;
    private javax.swing.JLabel tabRiwayatTitle;
    private javax.swing.JPanel tabRiwayatTitleArea;
    private javax.swing.JPanel tabShift;
    private javax.swing.JLabel tabShiftTitle;
    private javax.swing.JPanel tabShiftTitleArea;
    private javax.swing.JPanel tabSinkron;
    private javax.swing.JPanel tabSinkronContent;
    private javax.swing.JLabel tabSinkronTitle;
    private javax.swing.JPanel tabSinkronTitleArea;
    private javax.swing.JPanel tabTransaksi;
    private javax.swing.JLabel tabTransaksiTitle;
    private javax.swing.JPanel tabTransaksiTitleArea;
    private javax.swing.JTable tblAktivitas;
    private javax.swing.JTable tblKeranjang;
    private javax.swing.JTable tblProduk;
    private javax.swing.JTable tblReturKasir;
    private javax.swing.JTable tblRiwayat;
    private javax.swing.JTable tblSinkron;
    private javax.swing.JPanel transBody;
    private javax.swing.JPanel transactionLeft;
    private javax.swing.JPanel transactionRight;
    private javax.swing.JTextField txtCariBarang;
    private javax.swing.JTextField txtFisik;
    private javax.swing.JTextField txtJumlahBeli;
    private javax.swing.JTextField txtModalAwal;
    private javax.swing.JTextField txtNominal;
    private javax.swing.JTextField txtReturAlasan;
    private javax.swing.JTextField txtReturKode;
    private javax.swing.JTextField txtReturNo;
    private javax.swing.JTextField txtReturQty;
    // End of variables declaration//GEN-END:variables
}
