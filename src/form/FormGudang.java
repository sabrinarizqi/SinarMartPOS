package form;

import sinarmart.LoginService;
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
public final class FormGudang extends javax.swing.JFrame {
    private final DemoStore db = DemoStore.INSTANCE;
    public FormGudang() {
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
        btnNavBarang = new javax.swing.JButton();
        btnNavStok = new javax.swing.JButton();
        btnNavPenerimaan = new javax.swing.JButton();
        btnNavPesanan = new javax.swing.JButton();
        pageCards = new javax.swing.JPanel();
        tabDashboard = new javax.swing.JPanel();
        tabDashboardTitleArea = new javax.swing.JPanel();
        tabDashboardTitle = new javax.swing.JLabel();
        tabDashboardContent = new javax.swing.JPanel();
        gudangStatsStats = new javax.swing.JPanel();
        gudangStatsCard0 = new javax.swing.JPanel();
        gudangStatsStatLabel0 = new javax.swing.JLabel();
        gudangStatsStatValue0 = new javax.swing.JLabel();
        gudangStatsCard1 = new javax.swing.JPanel();
        gudangStatsStatLabel1 = new javax.swing.JLabel();
        gudangStatsStatValue1 = new javax.swing.JLabel();
        gudangStatsCard2 = new javax.swing.JPanel();
        gudangStatsStatLabel2 = new javax.swing.JLabel();
        gudangStatsStatValue2 = new javax.swing.JLabel();
        scrollTblStokRendah = new javax.swing.JScrollPane();
        tblStokRendah = new javax.swing.JTable();
        tabBarang = new javax.swing.JPanel();
        tabBarangTitleArea = new javax.swing.JPanel();
        tabBarangTitle = new javax.swing.JLabel();
        tabBarangContent = new javax.swing.JPanel();
        barangInputFields = new javax.swing.JPanel();
        barangInputFieldLabel0 = new javax.swing.JLabel();
        txtKodeBaru = new javax.swing.JTextField();
        barangInputFieldLabel1 = new javax.swing.JLabel();
        txtNamaBaru = new javax.swing.JTextField();
        barangInputFieldLabel2 = new javax.swing.JLabel();
        cmbKategori = new javax.swing.JComboBox();
        barangInputFieldLabel3 = new javax.swing.JLabel();
        txtSatuanBaru = new javax.swing.JTextField();
        barangInputFieldLabel4 = new javax.swing.JLabel();
        txtBeliBaru = new javax.swing.JTextField();
        barangInputFieldLabel5 = new javax.swing.JLabel();
        txtStokAwal = new javax.swing.JTextField();
        scrollTblBarang = new javax.swing.JScrollPane();
        tblBarang = new javax.swing.JTable();
        barangActions = new javax.swing.JPanel();
        btnSimpanBarang = new javax.swing.JButton();
        btnRefreshBarang = new javax.swing.JButton();
        btnNonaktifBarang = new javax.swing.JButton();
        tabStok = new javax.swing.JPanel();
        tabStokTitleArea = new javax.swing.JPanel();
        tabStokTitle = new javax.swing.JLabel();
        scrollTblSemuaStok = new javax.swing.JScrollPane();
        tblSemuaStok = new javax.swing.JTable();
        stokActions = new javax.swing.JPanel();
        btnRefreshStok = new javax.swing.JButton();
        btnFilterStok = new javax.swing.JButton();
        btnSemuaStok = new javax.swing.JButton();
        tabPenerimaan = new javax.swing.JPanel();
        tabPenerimaanTitleArea = new javax.swing.JPanel();
        tabPenerimaanTitle = new javax.swing.JLabel();
        tabPenerimaanContent = new javax.swing.JPanel();
        terimaFormFields = new javax.swing.JPanel();
        terimaFormFieldLabel0 = new javax.swing.JLabel();
        txtPenerimaanKode = new javax.swing.JTextField();
        terimaFormFieldLabel1 = new javax.swing.JLabel();
        txtPemasok = new javax.swing.JTextField();
        terimaFormFieldLabel2 = new javax.swing.JLabel();
        txtFaktur = new javax.swing.JTextField();
        terimaFormFieldLabel3 = new javax.swing.JLabel();
        txtBaik = new javax.swing.JTextField();
        terimaFormFieldLabel4 = new javax.swing.JLabel();
        txtRusak = new javax.swing.JTextField();
        scrollTblPenerimaan = new javax.swing.JScrollPane();
        tblPenerimaan = new javax.swing.JTable();
        terimaActions = new javax.swing.JPanel();
        btnCatatPenerimaan = new javax.swing.JButton();
        btnRefreshPenerimaan = new javax.swing.JButton();
        tabPesanan = new javax.swing.JPanel();
        tabPesananTitleArea = new javax.swing.JPanel();
        tabPesananTitle = new javax.swing.JLabel();
        tabPesananContent = new javax.swing.JPanel();
        poFormFields = new javax.swing.JPanel();
        poFormFieldLabel0 = new javax.swing.JLabel();
        txtPesanKode = new javax.swing.JTextField();
        poFormFieldLabel1 = new javax.swing.JLabel();
        txtPesanPemasok = new javax.swing.JTextField();
        poFormFieldLabel2 = new javax.swing.JLabel();
        txtPesanJumlah = new javax.swing.JTextField();
        scrollTblPesanan = new javax.swing.JScrollPane();
        tblPesanan = new javax.swing.JTable();
        poActions = new javax.swing.JPanel();
        btnBuatPesanan = new javax.swing.JButton();
        btnRefreshPesanan = new javax.swing.JButton();
        appFooter = new javax.swing.JPanel();
        btnKeluar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sinar Mart POS - Admin Gudang");

        rootPanel.setPreferredSize(new java.awt.Dimension(1180, 720));

        appHeader.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 22, 15, 22));

        appBrand.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        appBrand.setText("SINAR MART POS");

        appActor.setText("Admin Gudang");

        javax.swing.GroupLayout appHeaderLayout = new javax.swing.GroupLayout(appHeader);
        appHeader.setLayout(appHeaderLayout);
        appHeaderLayout.setHorizontalGroup(
            appHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(appHeaderLayout.createSequentialGroup()
                .addComponent(appBrand, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(appActor))
        );
        appHeaderLayout.setVerticalGroup(
            appHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(appActor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(appBrand, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        btnNavDashboard.setText("Dashboard");
        btnNavDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavDashboardActionPerformed(evt);
            }
        });

        btnNavBarang.setText("Data Barang");
        btnNavBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavBarangActionPerformed(evt);
            }
        });

        btnNavStok.setText("Monitoring Stok");
        btnNavStok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavStokActionPerformed(evt);
            }
        });

        btnNavPenerimaan.setText("Barang Masuk");
        btnNavPenerimaan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavPenerimaanActionPerformed(evt);
            }
        });

        btnNavPesanan.setText("Pesanan Pemasok");
        btnNavPesanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNavPesananActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout navPanelLayout = new javax.swing.GroupLayout(navPanel);
        navPanel.setLayout(navPanelLayout);
        navPanelLayout.setHorizontalGroup(
            navPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(navPanelLayout.createSequentialGroup()
                .addComponent(btnNavDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavStok, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavPenerimaan, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(btnNavPesanan, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 406, Short.MAX_VALUE))
        );
        navPanelLayout.setVerticalGroup(
            navPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnNavDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavStok, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavPenerimaan, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnNavPesanan, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pageCards.setLayout(new java.awt.CardLayout());

        tabDashboardTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabDashboardTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabDashboardTitle.setText("Dashboard Gudang");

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

        gudangStatsStats.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 0, 12, 0));

        gudangStatsCard0.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        gudangStatsStatLabel0.setText("TOTAL BARANG");

        gudangStatsStatValue0.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        gudangStatsStatValue0.setText("12");

        javax.swing.GroupLayout gudangStatsCard0Layout = new javax.swing.GroupLayout(gudangStatsCard0);
        gudangStatsCard0.setLayout(gudangStatsCard0Layout);
        gudangStatsCard0Layout.setHorizontalGroup(
            gudangStatsCard0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(gudangStatsStatLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(gudangStatsStatValue0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        gudangStatsCard0Layout.setVerticalGroup(
            gudangStatsCard0Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(gudangStatsCard0Layout.createSequentialGroup()
                .addComponent(gudangStatsStatLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(gudangStatsStatValue0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        gudangStatsCard1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        gudangStatsStatLabel1.setText("STOK MENIPIS");

        gudangStatsStatValue1.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        gudangStatsStatValue1.setText("3");

        javax.swing.GroupLayout gudangStatsCard1Layout = new javax.swing.GroupLayout(gudangStatsCard1);
        gudangStatsCard1.setLayout(gudangStatsCard1Layout);
        gudangStatsCard1Layout.setHorizontalGroup(
            gudangStatsCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(gudangStatsStatLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(gudangStatsStatValue1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        gudangStatsCard1Layout.setVerticalGroup(
            gudangStatsCard1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(gudangStatsCard1Layout.createSequentialGroup()
                .addComponent(gudangStatsStatLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(gudangStatsStatValue1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        gudangStatsCard2.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));

        gudangStatsStatLabel2.setText("PENERIMAAN MENUNGGU");

        gudangStatsStatValue2.setFont(new java.awt.Font("Segoe UI", 0, 19)); // NOI18N
        gudangStatsStatValue2.setText("1");

        javax.swing.GroupLayout gudangStatsCard2Layout = new javax.swing.GroupLayout(gudangStatsCard2);
        gudangStatsCard2.setLayout(gudangStatsCard2Layout);
        gudangStatsCard2Layout.setHorizontalGroup(
            gudangStatsCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(gudangStatsStatLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(gudangStatsStatValue2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        gudangStatsCard2Layout.setVerticalGroup(
            gudangStatsCard2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(gudangStatsCard2Layout.createSequentialGroup()
                .addComponent(gudangStatsStatLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(9, 9, 9)
                .addComponent(gudangStatsStatValue2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout gudangStatsStatsLayout = new javax.swing.GroupLayout(gudangStatsStats);
        gudangStatsStats.setLayout(gudangStatsStatsLayout);
        gudangStatsStatsLayout.setHorizontalGroup(
            gudangStatsStatsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(gudangStatsStatsLayout.createSequentialGroup()
                .addComponent(gudangStatsCard0, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(gudangStatsCard1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(gudangStatsCard2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        gudangStatsStatsLayout.setVerticalGroup(
            gudangStatsStatsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(gudangStatsCard0, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(gudangStatsCard1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(gudangStatsCard2, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        tblStokRendah.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"BRG-004", "Air Mineral 600 ml", "8", "20", "Menipis"}
            },
            new String [] {
                "Kode", "Barang", "Stok tersedia", "Minimum", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblStokRendah.setViewportView(tblStokRendah);

        javax.swing.GroupLayout tabDashboardContentLayout = new javax.swing.GroupLayout(tabDashboardContent);
        tabDashboardContent.setLayout(tabDashboardContentLayout);
        tabDashboardContentLayout.setHorizontalGroup(
            tabDashboardContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(gudangStatsStats, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblStokRendah, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabDashboardContentLayout.setVerticalGroup(
            tabDashboardContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabDashboardContentLayout.createSequentialGroup()
                .addComponent(gudangStatsStats, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblStokRendah, 0, 423, Short.MAX_VALUE))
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
                .addGap(0, 0, 0)
                .addComponent(tabDashboardContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pageCards.add(tabDashboard, "DASHBOARD");

        tabBarangTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabBarangTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabBarangTitle.setText("Kelola Data Barang");

        javax.swing.GroupLayout tabBarangTitleAreaLayout = new javax.swing.GroupLayout(tabBarangTitleArea);
        tabBarangTitleArea.setLayout(tabBarangTitleAreaLayout);
        tabBarangTitleAreaLayout.setHorizontalGroup(
            tabBarangTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabBarangTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabBarangTitleAreaLayout.setVerticalGroup(
            tabBarangTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabBarangTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        barangInputFields.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));

        barangInputFieldLabel0.setText("Kode / barcode");

        txtKodeBaru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKodeBaruActionPerformed(evt);
            }
        });

        barangInputFieldLabel1.setText("Nama barang");

        txtNamaBaru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNamaBaruActionPerformed(evt);
            }
        });

        barangInputFieldLabel2.setText("Kategori");

        cmbKategori.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "Sembako", "Minuman", "Makanan", "Perawatan", "Rumah Tangga" }));
        cmbKategori.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbKategoriActionPerformed(evt);
            }
        });

        barangInputFieldLabel3.setText("Satuan");

        txtSatuanBaru.setText("pcs");
        txtSatuanBaru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtSatuanBaruActionPerformed(evt);
            }
        });

        barangInputFieldLabel4.setText("Harga beli (Rp)");

        txtBeliBaru.setText("0");
        txtBeliBaru.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBeliBaruActionPerformed(evt);
            }
        });

        barangInputFieldLabel5.setText("Stok awal");

        txtStokAwal.setText("0");
        txtStokAwal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtStokAwalActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout barangInputFieldsLayout = new javax.swing.GroupLayout(barangInputFields);
        barangInputFields.setLayout(barangInputFieldsLayout);
        barangInputFieldsLayout.setHorizontalGroup(
            barangInputFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(barangInputFieldsLayout.createSequentialGroup()
                .addGroup(barangInputFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(barangInputFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(barangInputFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(barangInputFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(barangInputFieldLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(barangInputFieldLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(barangInputFieldLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10)
                .addGroup(barangInputFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtKodeBaru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtNamaBaru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtSatuanBaru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtBeliBaru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtStokAwal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        barangInputFieldsLayout.setVerticalGroup(
            barangInputFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(barangInputFieldsLayout.createSequentialGroup()
                .addGroup(barangInputFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(barangInputFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtKodeBaru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(barangInputFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(barangInputFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtNamaBaru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(barangInputFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(barangInputFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(barangInputFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(barangInputFieldLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtSatuanBaru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(barangInputFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(barangInputFieldLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtBeliBaru, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(barangInputFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(barangInputFieldLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtStokAwal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        tblBarang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"BRG-001", "Beras 5 kg", "Sembako", "Rp60.000", "Rp68.000", "24"}
            },
            new String [] {
                "Kode", "Nama", "Kategori", "Harga Beli", "Harga Jual", "Stok"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblBarang.setViewportView(tblBarang);

        javax.swing.GroupLayout tabBarangContentLayout = new javax.swing.GroupLayout(tabBarangContent);
        tabBarangContent.setLayout(tabBarangContentLayout);
        tabBarangContentLayout.setHorizontalGroup(
            tabBarangContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(barangInputFields, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblBarang, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabBarangContentLayout.setVerticalGroup(
            tabBarangContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabBarangContentLayout.createSequentialGroup()
                .addComponent(barangInputFields, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblBarang, 0, 236, Short.MAX_VALUE))
        );

        barangActions.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnSimpanBarang.setText("+ Simpan barang");
        btnSimpanBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanBarangActionPerformed(evt);
            }
        });

        btnRefreshBarang.setText("Perbarui daftar");
        btnRefreshBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshBarangActionPerformed(evt);
            }
        });

        btnNonaktifBarang.setText("Nonaktifkan barang terpilih");
        btnNonaktifBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNonaktifBarangActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout barangActionsLayout = new javax.swing.GroupLayout(barangActions);
        barangActions.setLayout(barangActionsLayout);
        barangActionsLayout.setHorizontalGroup(
            barangActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(barangActionsLayout.createSequentialGroup()
                .addComponent(btnSimpanBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnRefreshBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnNonaktifBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        barangActionsLayout.setVerticalGroup(
            barangActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnRefreshBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnNonaktifBarang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(barangActionsLayout.createSequentialGroup()
                .addComponent(btnSimpanBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tabBarangLayout = new javax.swing.GroupLayout(tabBarang);
        tabBarang.setLayout(tabBarangLayout);
        tabBarangLayout.setHorizontalGroup(
            tabBarangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabBarangTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tabBarangContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(barangActions, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabBarangLayout.setVerticalGroup(
            tabBarangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabBarangLayout.createSequentialGroup()
                .addComponent(tabBarangTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(tabBarangContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(barangActions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pageCards.add(tabBarang, "BARANG");

        tabStokTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabStokTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabStokTitle.setText("Monitoring Stok");

        javax.swing.GroupLayout tabStokTitleAreaLayout = new javax.swing.GroupLayout(tabStokTitleArea);
        tabStokTitleArea.setLayout(tabStokTitleAreaLayout);
        tabStokTitleAreaLayout.setHorizontalGroup(
            tabStokTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabStokTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabStokTitleAreaLayout.setVerticalGroup(
            tabStokTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabStokTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        tblSemuaStok.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"BRG-004", "Air Mineral 600 ml", "8", "20", "Stok rendah"}
            },
            new String [] {
                "Kode", "Barang", "Stok", "Minimum", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblSemuaStok.setViewportView(tblSemuaStok);

        stokActions.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnRefreshStok.setText("Perbarui stok");
        btnRefreshStok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshStokActionPerformed(evt);
            }
        });

        btnFilterStok.setText("Hanya stok menipis");
        btnFilterStok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFilterStokActionPerformed(evt);
            }
        });

        btnSemuaStok.setText("Tampilkan semua");
        btnSemuaStok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSemuaStokActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout stokActionsLayout = new javax.swing.GroupLayout(stokActions);
        stokActions.setLayout(stokActionsLayout);
        stokActionsLayout.setHorizontalGroup(
            stokActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(stokActionsLayout.createSequentialGroup()
                .addComponent(btnRefreshStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnFilterStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnSemuaStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        stokActionsLayout.setVerticalGroup(
            stokActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnFilterStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnSemuaStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(stokActionsLayout.createSequentialGroup()
                .addComponent(btnRefreshStok, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tabStokLayout = new javax.swing.GroupLayout(tabStok);
        tabStok.setLayout(tabStokLayout);
        tabStokLayout.setHorizontalGroup(
            tabStokLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabStokTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblSemuaStok, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(stokActions, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabStokLayout.setVerticalGroup(
            tabStokLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabStokLayout.createSequentialGroup()
                .addComponent(tabStokTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblSemuaStok, 0, 407, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(stokActions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pageCards.add(tabStok, "STOK");

        tabPenerimaanTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabPenerimaanTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabPenerimaanTitle.setText("Penerimaan Barang");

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

        terimaFormFields.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));

        terimaFormFieldLabel0.setText("Kode barang");

        txtPenerimaanKode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPenerimaanKodeActionPerformed(evt);
            }
        });

        terimaFormFieldLabel1.setText("Nama pemasok");

        txtPemasok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPemasokActionPerformed(evt);
            }
        });

        terimaFormFieldLabel2.setText("Jumlah faktur");

        txtFaktur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFakturActionPerformed(evt);
            }
        });

        terimaFormFieldLabel3.setText("Jumlah baik");

        txtBaik.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBaikActionPerformed(evt);
            }
        });

        terimaFormFieldLabel4.setText("Jumlah rusak");

        txtRusak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRusakActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout terimaFormFieldsLayout = new javax.swing.GroupLayout(terimaFormFields);
        terimaFormFields.setLayout(terimaFormFieldsLayout);
        terimaFormFieldsLayout.setHorizontalGroup(
            terimaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(terimaFormFieldsLayout.createSequentialGroup()
                .addGroup(terimaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(terimaFormFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(terimaFormFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(terimaFormFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(terimaFormFieldLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(terimaFormFieldLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10)
                .addGroup(terimaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPenerimaanKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPemasok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtFaktur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtBaik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtRusak, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        terimaFormFieldsLayout.setVerticalGroup(
            terimaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(terimaFormFieldsLayout.createSequentialGroup()
                .addGroup(terimaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(terimaFormFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPenerimaanKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(terimaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(terimaFormFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPemasok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(terimaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(terimaFormFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtFaktur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(terimaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(terimaFormFieldLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtBaik, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(terimaFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(terimaFormFieldLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtRusak, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        tblPenerimaan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"RCV-001", "Air Mineral 600 ml", "PT Segar Abadi", "22", "2", "Menunggu"}
            },
            new String [] {
                "No Penerimaan", "Barang", "Pemasok", "Baik", "Rusak", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblPenerimaan.setViewportView(tblPenerimaan);

        javax.swing.GroupLayout tabPenerimaanContentLayout = new javax.swing.GroupLayout(tabPenerimaanContent);
        tabPenerimaanContent.setLayout(tabPenerimaanContentLayout);
        tabPenerimaanContentLayout.setHorizontalGroup(
            tabPenerimaanContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(terimaFormFields, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblPenerimaan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabPenerimaanContentLayout.setVerticalGroup(
            tabPenerimaanContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabPenerimaanContentLayout.createSequentialGroup()
                .addComponent(terimaFormFields, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblPenerimaan, 0, 270, Short.MAX_VALUE))
        );

        terimaActions.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnCatatPenerimaan.setText("Catat penerimaan");
        btnCatatPenerimaan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCatatPenerimaanActionPerformed(evt);
            }
        });

        btnRefreshPenerimaan.setText("Perbarui status");
        btnRefreshPenerimaan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshPenerimaanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout terimaActionsLayout = new javax.swing.GroupLayout(terimaActions);
        terimaActions.setLayout(terimaActionsLayout);
        terimaActionsLayout.setHorizontalGroup(
            terimaActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(terimaActionsLayout.createSequentialGroup()
                .addComponent(btnCatatPenerimaan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnRefreshPenerimaan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        terimaActionsLayout.setVerticalGroup(
            terimaActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnRefreshPenerimaan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(terimaActionsLayout.createSequentialGroup()
                .addComponent(btnCatatPenerimaan, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tabPenerimaanLayout = new javax.swing.GroupLayout(tabPenerimaan);
        tabPenerimaan.setLayout(tabPenerimaanLayout);
        tabPenerimaanLayout.setHorizontalGroup(
            tabPenerimaanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabPenerimaanTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tabPenerimaanContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(terimaActions, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabPenerimaanLayout.setVerticalGroup(
            tabPenerimaanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabPenerimaanLayout.createSequentialGroup()
                .addComponent(tabPenerimaanTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(tabPenerimaanContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(terimaActions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pageCards.add(tabPenerimaan, "PENERIMAAN");

        tabPesananTitleArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 18, 14, 18));

        tabPesananTitle.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        tabPesananTitle.setText("Pesanan Pemasok");

        javax.swing.GroupLayout tabPesananTitleAreaLayout = new javax.swing.GroupLayout(tabPesananTitleArea);
        tabPesananTitleArea.setLayout(tabPesananTitleAreaLayout);
        tabPesananTitleAreaLayout.setHorizontalGroup(
            tabPesananTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabPesananTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabPesananTitleAreaLayout.setVerticalGroup(
            tabPesananTitleAreaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabPesananTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        poFormFields.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 16, 14, 16));

        poFormFieldLabel0.setText("Kode barang");

        txtPesanKode.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPesanKodeActionPerformed(evt);
            }
        });

        poFormFieldLabel1.setText("Nama pemasok");

        txtPesanPemasok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPesanPemasokActionPerformed(evt);
            }
        });

        poFormFieldLabel2.setText("Jumlah pesanan");

        txtPesanJumlah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtPesanJumlahActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout poFormFieldsLayout = new javax.swing.GroupLayout(poFormFields);
        poFormFields.setLayout(poFormFieldsLayout);
        poFormFieldsLayout.setHorizontalGroup(
            poFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(poFormFieldsLayout.createSequentialGroup()
                .addGroup(poFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(poFormFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(poFormFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(poFormFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10)
                .addGroup(poFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPesanKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPesanPemasok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPesanJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        poFormFieldsLayout.setVerticalGroup(
            poFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(poFormFieldsLayout.createSequentialGroup()
                .addGroup(poFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(poFormFieldLabel0, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPesanKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(poFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(poFormFieldLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPesanPemasok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(9, 9, 9)
                .addGroup(poFormFieldsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(poFormFieldLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtPesanJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        tblPesanan.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"PO-001", "PT Segar Abadi", "Air Mineral 600 ml", "48", "Dipesan"}
            },
            new String [] {
                "Nomor PO", "Pemasok", "Barang", "Jumlah", "Status"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTblPesanan.setViewportView(tblPesanan);

        javax.swing.GroupLayout tabPesananContentLayout = new javax.swing.GroupLayout(tabPesananContent);
        tabPesananContent.setLayout(tabPesananContentLayout);
        tabPesananContentLayout.setHorizontalGroup(
            tabPesananContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(poFormFields, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollTblPesanan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabPesananContentLayout.setVerticalGroup(
            tabPesananContentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabPesananContentLayout.createSequentialGroup()
                .addComponent(poFormFields, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(scrollTblPesanan, 0, 334, Short.MAX_VALUE))
        );

        poActions.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 13, 10, 13));

        btnBuatPesanan.setText("Buat pesanan");
        btnBuatPesanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuatPesananActionPerformed(evt);
            }
        });

        btnRefreshPesanan.setText("Refresh daftar");
        btnRefreshPesanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshPesananActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout poActionsLayout = new javax.swing.GroupLayout(poActions);
        poActions.setLayout(poActionsLayout);
        poActionsLayout.setHorizontalGroup(
            poActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(poActionsLayout.createSequentialGroup()
                .addComponent(btnBuatPesanan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(btnRefreshPesanan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        poActionsLayout.setVerticalGroup(
            poActionsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnRefreshPesanan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(poActionsLayout.createSequentialGroup()
                .addComponent(btnBuatPesanan, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tabPesananLayout = new javax.swing.GroupLayout(tabPesanan);
        tabPesanan.setLayout(tabPesananLayout);
        tabPesananLayout.setHorizontalGroup(
            tabPesananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(tabPesananTitleArea, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(tabPesananContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(poActions, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        tabPesananLayout.setVerticalGroup(
            tabPesananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tabPesananLayout.createSequentialGroup()
                .addComponent(tabPesananTitleArea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addComponent(tabPesananContent, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(7, 7, 7)
                .addComponent(poActions, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pageCards.add(tabPesanan, "PESANAN");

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
        java.util.List<Object[]> products=new ArrayList<>(),low=new ArrayList<>();
        for(Barang b:db.daftarBarang()){
            products.add(new Object[]{b.getKode(),b.getNama(),b.getKategori(),money(b.getHargaBeli()),money(b.getHargaJual()),b.getStok()});
            if(b.isAktif()&&b.getStok()<b.getStokMinimum())low.add(new Object[]{b.getKode(),b.getNama(),b.getStok(),b.getStokMinimum(),"Stok menipis"});
        }
        tblBarang.setModel(model(products.toArray(new Object[0][]),"Kode","Nama","Kategori","Harga Beli","Harga Jual","Stok"));
        tblStokRendah.setModel(model(low.toArray(new Object[0][]),"Kode","Barang","Stok tersedia","Minimum","Status"));
        gudangStatsStatValue0.setText(""+products.size());gudangStatsStatValue1.setText(""+low.size());
        gudangStatsStatValue2.setText(""+db.daftarPenerimaan().stream().filter(r->r.status.startsWith("MENUNGGU")).count());
        refreshStock(false);
        java.util.List<Object[]> receipts=new ArrayList<>();for(DemoStore.Penerimaan p:db.daftarPenerimaan())receipts.add(new Object[]{p.id,p.namaBarang,p.pemasok,p.jumlahBaik,p.jumlahRusak,p.status});
        tblPenerimaan.setModel(model(receipts.toArray(new Object[0][]),"No Penerimaan","Barang","Pemasok","Baik","Rusak","Status"));
        java.util.List<Object[]> orders=new ArrayList<>();for(DemoStore.Pesanan p:db.daftarPesanan())orders.add(new Object[]{p.id,p.pemasok,p.namaBarang,p.jumlah,p.status});
        tblPesanan.setModel(model(orders.toArray(new Object[0][]),"Nomor PO","Pemasok","Barang","Jumlah","Status"));
    }
    private void refreshStock(boolean onlyLow){
        java.util.List<Object[]> rows=new ArrayList<>();for(Barang b:db.daftarBarang()){
            if(onlyLow && b.getStok()>=b.getStokMinimum())continue;
            rows.add(new Object[]{b.getKode(),b.getNama(),b.getStok(),b.getStokMinimum(),b.getStok()<b.getStokMinimum()?"MENIPIS":"CUKUP"});
        }
        tblSemuaStok.setModel(model(rows.toArray(new Object[0][]),"Kode","Barang","Stok","Minimum","Status"));
    }
    private void saveProduct(){
        try{db.tambahBarang(txtKodeBaru.getText().trim(),txtNamaBaru.getText().trim(),(String)cmbKategori.getSelectedItem(),txtSatuanBaru.getText().trim(),number(txtBeliBaru.getText(),"Harga beli"),qty(txtStokAwal.getText(),"Stok awal"));
            info("Barang disimpan. Pemilik perlu menetapkan harga jual.");refreshAll();
        }catch(Exception e){error(e);}
    }
    private void disableProduct(){
        try{int row=tblBarang.getSelectedRow();if(row<0)throw new IllegalArgumentException("Pilih barang dari daftar.");
            String kode=tblBarang.getValueAt(row,0).toString();db.setStatusBarang(kode,false);info("Barang dinonaktifkan; riwayat tidak dihapus.");refreshAll();
        }catch(Exception e){error(e);}
    }
    private void receive(){
        try{
            String metode=(String)JOptionPane.showInputDialog(this,"Cara pembayaran kepada pemasok:","Penerimaan Barang",
                JOptionPane.QUESTION_MESSAGE,null,new String[]{"tunai","utang"},"tunai");
            if(metode==null)return;
            java.time.LocalDate due=null;
            if("utang".equals(metode)) {
                String input=JOptionPane.showInputDialog(this,"Tanggal jatuh tempo (YYYY-MM-DD):");
                if(input==null)return;
                due=java.time.LocalDate.parse(input.trim());
            }
            db.buatPenerimaan(txtPenerimaanKode.getText().trim(),txtPemasok.getText().trim(),qty(txtFaktur.getText(),"Faktur"),
                 qty(txtBaik.getText(),"Baik"),qty(txtRusak.getText(),"Rusak"),metode,due);
            info("Penerimaan tersimpan sementara. Stok bertambah setelah Pemilik menyetujui.");refreshAll();
        }catch(Exception e){error(e);}
    }
    private void order(){
        try{db.buatPesanan(txtPesanPemasok.getText().trim(),txtPesanKode.getText().trim(),qty(txtPesanJumlah.getText(),"Jumlah pesanan"));
            info("Pesanan dicatat.");refreshAll();
        }catch(Exception e){error(e);}
    }


    /** Pindah halaman tanpa JTabbedPane. Panel-panel tetap bisa diedit di Design. */
    private void tampilkanHalaman(String kartu) {
        java.awt.CardLayout pengatur = (java.awt.CardLayout) pageCards.getLayout();
        pengatur.show(pageCards, kartu);
    }

    private void btnNavDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavDashboardActionPerformed
        tampilkanHalaman("DASHBOARD");
    }//GEN-LAST:event_btnNavDashboardActionPerformed

    private void btnNavBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavBarangActionPerformed
        tampilkanHalaman("BARANG");
    }//GEN-LAST:event_btnNavBarangActionPerformed

    private void btnNavStokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavStokActionPerformed
        tampilkanHalaman("STOK");
    }//GEN-LAST:event_btnNavStokActionPerformed

    private void btnNavPenerimaanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavPenerimaanActionPerformed
        tampilkanHalaman("PENERIMAAN");
    }//GEN-LAST:event_btnNavPenerimaanActionPerformed

    private void btnNavPesananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNavPesananActionPerformed
        tampilkanHalaman("PESANAN");
    }//GEN-LAST:event_btnNavPesananActionPerformed

    // Action events managed by GUI Builder. Double-click JButton in Design to edit handlers.
    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        logout();
    }//GEN-LAST:event_btnKeluarActionPerformed

    private void btnSimpanBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanBarangActionPerformed
        saveProduct();
    }//GEN-LAST:event_btnSimpanBarangActionPerformed

    private void btnRefreshBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshBarangActionPerformed
        refreshAll();
    }//GEN-LAST:event_btnRefreshBarangActionPerformed

    private void btnNonaktifBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNonaktifBarangActionPerformed
        disableProduct();
    }//GEN-LAST:event_btnNonaktifBarangActionPerformed

    private void btnRefreshStokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshStokActionPerformed
        refreshStock(false);
    }//GEN-LAST:event_btnRefreshStokActionPerformed

    private void btnFilterStokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterStokActionPerformed
        refreshStock(true);
    }//GEN-LAST:event_btnFilterStokActionPerformed

    private void btnSemuaStokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSemuaStokActionPerformed
        refreshStock(false);
    }//GEN-LAST:event_btnSemuaStokActionPerformed

    private void btnCatatPenerimaanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCatatPenerimaanActionPerformed
        receive();
    }//GEN-LAST:event_btnCatatPenerimaanActionPerformed

    private void btnRefreshPenerimaanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshPenerimaanActionPerformed
        refreshAll();
    }//GEN-LAST:event_btnRefreshPenerimaanActionPerformed

    private void btnBuatPesananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuatPesananActionPerformed
        order();
    }//GEN-LAST:event_btnBuatPesananActionPerformed

    private void btnRefreshPesananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshPesananActionPerformed
        refreshAll();
    }//GEN-LAST:event_btnRefreshPesananActionPerformed


    // Additional events available directly from the GUI Builder (Design > Source).
    private void txtKodeBaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKodeBaruActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtKodeBaruActionPerformed

    private void txtNamaBaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNamaBaruActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtNamaBaruActionPerformed

    private void cmbKategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbKategoriActionPerformed
        // Pilihan siap dikembangkan untuk kebutuhan validasi berikutnya.
    }//GEN-LAST:event_cmbKategoriActionPerformed

    private void txtSatuanBaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtSatuanBaruActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtSatuanBaruActionPerformed

    private void txtBeliBaruActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBeliBaruActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtBeliBaruActionPerformed

    private void txtStokAwalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtStokAwalActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtStokAwalActionPerformed

    private void txtPenerimaanKodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPenerimaanKodeActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtPenerimaanKodeActionPerformed

    private void txtPemasokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPemasokActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtPemasokActionPerformed

    private void txtFakturActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFakturActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtFakturActionPerformed

    private void txtBaikActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBaikActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtBaikActionPerformed

    private void txtRusakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRusakActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtRusakActionPerformed

    private void txtPesanKodeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPesanKodeActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtPesanKodeActionPerformed

    private void txtPesanPemasokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPesanPemasokActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtPesanPemasokActionPerformed

    private void txtPesanJumlahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPesanJumlahActionPerformed
        ((javax.swing.JComponent) evt.getSource()).transferFocus();
    }//GEN-LAST:event_txtPesanJumlahActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel appActor;
    private javax.swing.JLabel appBrand;
    private javax.swing.JPanel appFooter;
    private javax.swing.JPanel appHeader;
    private javax.swing.JPanel barangActions;
    private javax.swing.JLabel barangInputFieldLabel0;
    private javax.swing.JLabel barangInputFieldLabel1;
    private javax.swing.JLabel barangInputFieldLabel2;
    private javax.swing.JLabel barangInputFieldLabel3;
    private javax.swing.JLabel barangInputFieldLabel4;
    private javax.swing.JLabel barangInputFieldLabel5;
    private javax.swing.JPanel barangInputFields;
    private javax.swing.JButton btnBuatPesanan;
    private javax.swing.JButton btnCatatPenerimaan;
    private javax.swing.JButton btnFilterStok;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnNavBarang;
    private javax.swing.JButton btnNavDashboard;
    private javax.swing.JButton btnNavPenerimaan;
    private javax.swing.JButton btnNavPesanan;
    private javax.swing.JButton btnNavStok;
    private javax.swing.JButton btnNonaktifBarang;
    private javax.swing.JButton btnRefreshBarang;
    private javax.swing.JButton btnRefreshPenerimaan;
    private javax.swing.JButton btnRefreshPesanan;
    private javax.swing.JButton btnRefreshStok;
    private javax.swing.JButton btnSemuaStok;
    private javax.swing.JButton btnSimpanBarang;
    private javax.swing.JComboBox cmbKategori;
    private javax.swing.JPanel gudangStatsCard0;
    private javax.swing.JPanel gudangStatsCard1;
    private javax.swing.JPanel gudangStatsCard2;
    private javax.swing.JLabel gudangStatsStatLabel0;
    private javax.swing.JLabel gudangStatsStatLabel1;
    private javax.swing.JLabel gudangStatsStatLabel2;
    private javax.swing.JLabel gudangStatsStatValue0;
    private javax.swing.JLabel gudangStatsStatValue1;
    private javax.swing.JLabel gudangStatsStatValue2;
    private javax.swing.JPanel gudangStatsStats;
    private javax.swing.JPanel navPanel;
    private javax.swing.JPanel pageCards;
    private javax.swing.JPanel poActions;
    private javax.swing.JLabel poFormFieldLabel0;
    private javax.swing.JLabel poFormFieldLabel1;
    private javax.swing.JLabel poFormFieldLabel2;
    private javax.swing.JPanel poFormFields;
    private javax.swing.JPanel rootPanel;
    private javax.swing.JScrollPane scrollTblBarang;
    private javax.swing.JScrollPane scrollTblPenerimaan;
    private javax.swing.JScrollPane scrollTblPesanan;
    private javax.swing.JScrollPane scrollTblSemuaStok;
    private javax.swing.JScrollPane scrollTblStokRendah;
    private javax.swing.JPanel stokActions;
    private javax.swing.JPanel tabBarang;
    private javax.swing.JPanel tabBarangContent;
    private javax.swing.JLabel tabBarangTitle;
    private javax.swing.JPanel tabBarangTitleArea;
    private javax.swing.JPanel tabDashboard;
    private javax.swing.JPanel tabDashboardContent;
    private javax.swing.JLabel tabDashboardTitle;
    private javax.swing.JPanel tabDashboardTitleArea;
    private javax.swing.JPanel tabPenerimaan;
    private javax.swing.JPanel tabPenerimaanContent;
    private javax.swing.JLabel tabPenerimaanTitle;
    private javax.swing.JPanel tabPenerimaanTitleArea;
    private javax.swing.JPanel tabPesanan;
    private javax.swing.JPanel tabPesananContent;
    private javax.swing.JLabel tabPesananTitle;
    private javax.swing.JPanel tabPesananTitleArea;
    private javax.swing.JPanel tabStok;
    private javax.swing.JLabel tabStokTitle;
    private javax.swing.JPanel tabStokTitleArea;
    private javax.swing.JTable tblBarang;
    private javax.swing.JTable tblPenerimaan;
    private javax.swing.JTable tblPesanan;
    private javax.swing.JTable tblSemuaStok;
    private javax.swing.JTable tblStokRendah;
    private javax.swing.JPanel terimaActions;
    private javax.swing.JLabel terimaFormFieldLabel0;
    private javax.swing.JLabel terimaFormFieldLabel1;
    private javax.swing.JLabel terimaFormFieldLabel2;
    private javax.swing.JLabel terimaFormFieldLabel3;
    private javax.swing.JLabel terimaFormFieldLabel4;
    private javax.swing.JPanel terimaFormFields;
    private javax.swing.JTextField txtBaik;
    private javax.swing.JTextField txtBeliBaru;
    private javax.swing.JTextField txtFaktur;
    private javax.swing.JTextField txtKodeBaru;
    private javax.swing.JTextField txtNamaBaru;
    private javax.swing.JTextField txtPemasok;
    private javax.swing.JTextField txtPenerimaanKode;
    private javax.swing.JTextField txtPesanJumlah;
    private javax.swing.JTextField txtPesanKode;
    private javax.swing.JTextField txtPesanPemasok;
    private javax.swing.JTextField txtRusak;
    private javax.swing.JTextField txtSatuanBaru;
    private javax.swing.JTextField txtStokAwal;
    // End of variables declaration//GEN-END:variables
}
