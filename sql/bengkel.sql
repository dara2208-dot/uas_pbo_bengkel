-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 23, 2026 at 02:04 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.1.25

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `bengkel`
--

-- --------------------------------------------------------

--
-- Table structure for table `detail_servis`
--

CREATE TABLE `detail_servis` (
  `id` int(11) NOT NULL,
  `no_servis` varchar(20) NOT NULL,
  `kode_item` varchar(20) NOT NULL,
  `jumlah` int(11) NOT NULL,
  `subtotal` decimal(12,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `detail_servis`
--

INSERT INTO `detail_servis` (`id`, `no_servis`, `kode_item`, `jumlah`, `subtotal`) VALUES
(1, 'SRV-001', 'JS-01', 1, 30000.00),
(2, 'SRV-001', 'SP-01', 2, 110000.00),
(3, 'SRV-001', 'SP-02', 1, 40000.00),
(4, 'SRV-002', 'JS-02', 1, 40000.00),
(5, 'SRV-002', 'SP-02', 1, 40000.00),
(6, 'SRV-003', 'JS-03', 1, 75000.00),
(7, 'SRV-003', 'SP-03', 4, 100000.00),
(8, 'SRV-004', 'JS-01', 1, 30000.00),
(9, 'SRV-004', 'SP-01', 1, 55000.00),
(10, 'SRV-005', 'JS-01', 1, 30000.00),
(11, 'SRV-005', 'SP-01', 2, 110000.00),
(12, 'SRV-006', 'SP-01', 1, 55000.00),
(14, 'SRV-101', 'JU-008', 1, 25000.00),
(15, 'SRV-102', 'JU-015', 1, 60000.00),
(16, 'SRV-103', 'JU-022', 1, 55000.00),
(17, 'SRV-104', 'JU-029', 1, 50000.00),
(18, 'SRV-105', 'JU-036', 1, 45000.00),
(19, 'SRV-106', 'JU-003', 1, 40000.00),
(20, 'SRV-107', 'JU-010', 1, 35000.00),
(21, 'SRV-108', 'JU-017', 1, 30000.00),
(22, 'SRV-109', 'JU-024', 1, 25000.00),
(23, 'SRV-110', 'JU-031', 1, 60000.00),
(24, 'SRV-111', 'JU-038', 1, 55000.00),
(25, 'SRV-112', 'JU-005', 1, 50000.00),
(26, 'SRV-113', 'JU-012', 1, 45000.00),
(27, 'SRV-114', 'JU-019', 1, 40000.00),
(28, 'SRV-115', 'JU-026', 1, 35000.00),
(29, 'SRV-116', 'JU-033', 1, 30000.00),
(30, 'SRV-117', 'JU-040', 1, 25000.00),
(31, 'SRV-118', 'JU-007', 1, 60000.00),
(32, 'SRV-119', 'JU-014', 1, 55000.00),
(33, 'SRV-120', 'JU-021', 1, 50000.00),
(34, 'SRV-121', 'JU-028', 1, 45000.00),
(35, 'SRV-122', 'JU-035', 1, 40000.00),
(36, 'SRV-123', 'JU-002', 1, 35000.00),
(37, 'SRV-124', 'JU-009', 1, 30000.00),
(38, 'SRV-125', 'JU-016', 1, 25000.00),
(39, 'SRV-126', 'JU-023', 1, 60000.00),
(40, 'SRV-127', 'JU-030', 1, 55000.00),
(41, 'SRV-128', 'JU-037', 1, 50000.00),
(42, 'SRV-129', 'JU-004', 1, 45000.00),
(43, 'SRV-130', 'JU-011', 1, 40000.00),
(44, 'SRV-131', 'JU-018', 1, 35000.00),
(45, 'SRV-132', 'JU-025', 1, 30000.00),
(46, 'SRV-133', 'JU-032', 1, 25000.00),
(47, 'SRV-134', 'JU-039', 1, 60000.00),
(48, 'SRV-135', 'JU-006', 1, 55000.00),
(49, 'SRV-136', 'JU-013', 1, 50000.00),
(50, 'SRV-137', 'JU-020', 1, 45000.00),
(51, 'SRV-138', 'JU-027', 1, 40000.00),
(52, 'SRV-139', 'JU-034', 1, 35000.00),
(53, 'SRV-140', 'JU-001', 1, 30000.00),
(54, 'SRV-141', 'JU-008', 1, 25000.00),
(55, 'SRV-142', 'JU-015', 1, 60000.00),
(56, 'SRV-143', 'JU-022', 1, 55000.00),
(57, 'SRV-144', 'JU-029', 1, 50000.00),
(58, 'SRV-145', 'JU-036', 1, 45000.00),
(59, 'SRV-146', 'JU-003', 1, 40000.00),
(60, 'SRV-147', 'JU-010', 1, 35000.00),
(61, 'SRV-148', 'JU-017', 1, 30000.00),
(62, 'SRV-149', 'JU-024', 1, 25000.00),
(63, 'SRV-150', 'JU-031', 1, 60000.00),
(64, 'SRV-151', 'JU-038', 1, 55000.00),
(65, 'SRV-152', 'JU-005', 1, 50000.00),
(66, 'SRV-153', 'JU-012', 1, 45000.00),
(67, 'SRV-154', 'JU-019', 1, 40000.00),
(68, 'SRV-155', 'JU-026', 1, 35000.00),
(69, 'SRV-156', 'JU-033', 1, 30000.00),
(70, 'SRV-157', 'JU-040', 1, 25000.00),
(71, 'SRV-158', 'JU-007', 1, 60000.00),
(72, 'SRV-159', 'JU-014', 1, 55000.00),
(73, 'SRV-160', 'JU-021', 1, 50000.00),
(74, 'SRV-161', 'JU-028', 1, 45000.00),
(75, 'SRV-162', 'JU-035', 1, 40000.00),
(76, 'SRV-163', 'JU-002', 1, 35000.00),
(77, 'SRV-164', 'JU-009', 1, 30000.00),
(78, 'SRV-165', 'JU-016', 1, 25000.00),
(79, 'SRV-166', 'JU-023', 1, 60000.00),
(80, 'SRV-167', 'JU-030', 1, 55000.00),
(81, 'SRV-168', 'JU-037', 1, 50000.00),
(82, 'SRV-169', 'JU-004', 1, 45000.00),
(83, 'SRV-170', 'JU-011', 1, 40000.00),
(84, 'SRV-171', 'JU-018', 1, 35000.00),
(85, 'SRV-172', 'JU-025', 1, 30000.00),
(86, 'SRV-173', 'JU-032', 1, 25000.00),
(87, 'SRV-174', 'JU-039', 1, 60000.00),
(88, 'SRV-175', 'JU-006', 1, 55000.00),
(89, 'SRV-176', 'JU-013', 1, 50000.00),
(90, 'SRV-177', 'JU-020', 1, 45000.00),
(91, 'SRV-178', 'JU-027', 1, 40000.00),
(92, 'SRV-179', 'JU-034', 1, 35000.00),
(93, 'SRV-180', 'JU-001', 1, 30000.00),
(94, 'SRV-181', 'JU-008', 1, 25000.00),
(95, 'SRV-182', 'JU-015', 1, 60000.00),
(96, 'SRV-183', 'JU-022', 1, 55000.00),
(97, 'SRV-184', 'JU-029', 1, 50000.00),
(98, 'SRV-185', 'JU-036', 1, 45000.00),
(99, 'SRV-186', 'JU-003', 1, 40000.00),
(100, 'SRV-187', 'JU-010', 1, 35000.00),
(101, 'SRV-188', 'JU-017', 1, 30000.00),
(102, 'SRV-189', 'JU-024', 1, 25000.00),
(103, 'SRV-190', 'JU-031', 1, 60000.00),
(104, 'SRV-191', 'JU-038', 1, 55000.00),
(105, 'SRV-192', 'JU-005', 1, 50000.00),
(106, 'SRV-193', 'JU-012', 1, 45000.00),
(107, 'SRV-194', 'JU-019', 1, 40000.00),
(108, 'SRV-195', 'JU-026', 1, 35000.00),
(109, 'SRV-196', 'JU-033', 1, 30000.00),
(110, 'SRV-197', 'JU-040', 1, 25000.00),
(111, 'SRV-198', 'JU-007', 1, 60000.00),
(112, 'SRV-199', 'JU-014', 1, 55000.00),
(113, 'SRV-200', 'JU-021', 1, 50000.00),
(141, 'SRV-101', 'SU-012', 2, 20000.00),
(142, 'SRV-102', 'SU-023', 3, 277500.00),
(143, 'SRV-103', 'SU-034', 1, 85000.00),
(144, 'SRV-104', 'SU-045', 2, 155000.00),
(145, 'SRV-105', 'SU-056', 3, 210000.00),
(146, 'SRV-106', 'SU-007', 1, 62500.00),
(147, 'SRV-107', 'SU-018', 2, 110000.00),
(148, 'SRV-108', 'SU-029', 3, 142500.00),
(149, 'SRV-109', 'SU-040', 1, 40000.00),
(150, 'SRV-110', 'SU-051', 2, 65000.00),
(151, 'SRV-111', 'SU-002', 3, 75000.00),
(152, 'SRV-112', 'SU-013', 1, 17500.00),
(153, 'SRV-113', 'SU-024', 2, 20000.00),
(154, 'SRV-114', 'SU-035', 3, 277500.00),
(155, 'SRV-115', 'SU-046', 1, 85000.00),
(156, 'SRV-116', 'SU-057', 2, 155000.00),
(157, 'SRV-117', 'SU-008', 3, 210000.00),
(158, 'SRV-118', 'SU-019', 1, 62500.00),
(159, 'SRV-119', 'SU-030', 2, 110000.00),
(160, 'SRV-120', 'SU-041', 3, 142500.00),
(161, 'SRV-121', 'SU-052', 1, 40000.00),
(162, 'SRV-122', 'SU-003', 2, 65000.00),
(163, 'SRV-123', 'SU-014', 3, 75000.00),
(164, 'SRV-124', 'SU-025', 1, 17500.00),
(165, 'SRV-125', 'SU-036', 2, 20000.00),
(166, 'SRV-126', 'SU-047', 3, 277500.00),
(167, 'SRV-127', 'SU-058', 1, 85000.00),
(168, 'SRV-128', 'SU-009', 2, 155000.00),
(169, 'SRV-129', 'SU-020', 3, 210000.00),
(170, 'SRV-130', 'SU-031', 1, 62500.00),
(171, 'SRV-131', 'SU-042', 2, 110000.00),
(172, 'SRV-132', 'SU-053', 3, 142500.00),
(173, 'SRV-133', 'SU-004', 1, 40000.00),
(174, 'SRV-134', 'SU-015', 2, 65000.00),
(175, 'SRV-135', 'SU-026', 3, 75000.00),
(176, 'SRV-136', 'SU-037', 1, 17500.00),
(177, 'SRV-137', 'SU-048', 2, 20000.00),
(178, 'SRV-138', 'SU-059', 3, 277500.00),
(179, 'SRV-139', 'SU-010', 1, 85000.00),
(180, 'SRV-140', 'SU-021', 2, 155000.00),
(181, 'SRV-141', 'SU-032', 3, 210000.00),
(182, 'SRV-142', 'SU-043', 1, 62500.00),
(183, 'SRV-143', 'SU-054', 2, 110000.00),
(184, 'SRV-144', 'SU-005', 3, 142500.00),
(185, 'SRV-145', 'SU-016', 1, 40000.00),
(186, 'SRV-146', 'SU-027', 2, 65000.00),
(187, 'SRV-147', 'SU-038', 3, 75000.00),
(188, 'SRV-148', 'SU-049', 1, 17500.00),
(189, 'SRV-149', 'SU-060', 2, 20000.00),
(190, 'SRV-150', 'SU-011', 3, 277500.00),
(191, 'SRV-151', 'SU-022', 1, 85000.00),
(192, 'SRV-152', 'SU-033', 2, 155000.00),
(193, 'SRV-153', 'SU-044', 3, 210000.00),
(194, 'SRV-154', 'SU-055', 1, 62500.00),
(195, 'SRV-155', 'SU-006', 2, 110000.00),
(196, 'SRV-156', 'SU-017', 3, 142500.00),
(197, 'SRV-157', 'SU-028', 1, 40000.00),
(198, 'SRV-158', 'SU-039', 2, 65000.00),
(199, 'SRV-159', 'SU-050', 3, 75000.00),
(200, 'SRV-160', 'SU-001', 1, 17500.00),
(201, 'SRV-161', 'SU-012', 2, 20000.00),
(202, 'SRV-162', 'SU-023', 3, 277500.00),
(203, 'SRV-163', 'SU-034', 1, 85000.00),
(204, 'SRV-164', 'SU-045', 2, 155000.00),
(205, 'SRV-165', 'SU-056', 3, 210000.00),
(206, 'SRV-166', 'SU-007', 1, 62500.00),
(207, 'SRV-167', 'SU-018', 2, 110000.00),
(208, 'SRV-168', 'SU-029', 3, 142500.00),
(209, 'SRV-169', 'SU-040', 1, 40000.00),
(210, 'SRV-170', 'SU-051', 2, 65000.00),
(211, 'SRV-171', 'SU-002', 3, 75000.00),
(212, 'SRV-172', 'SU-013', 1, 17500.00),
(213, 'SRV-173', 'SU-024', 2, 20000.00),
(214, 'SRV-174', 'SU-035', 3, 277500.00),
(215, 'SRV-175', 'SU-046', 1, 85000.00),
(216, 'SRV-176', 'SU-057', 2, 155000.00),
(217, 'SRV-177', 'SU-008', 3, 210000.00),
(218, 'SRV-178', 'SU-019', 1, 62500.00),
(219, 'SRV-179', 'SU-030', 2, 110000.00),
(220, 'SRV-180', 'SU-041', 3, 142500.00),
(221, 'SRV-181', 'SU-052', 1, 40000.00),
(222, 'SRV-182', 'SU-003', 2, 65000.00),
(223, 'SRV-183', 'SU-014', 3, 75000.00),
(224, 'SRV-184', 'SU-025', 1, 17500.00),
(225, 'SRV-185', 'SU-036', 2, 20000.00),
(226, 'SRV-186', 'SU-047', 3, 277500.00),
(227, 'SRV-187', 'SU-058', 1, 85000.00),
(228, 'SRV-188', 'SU-009', 2, 155000.00),
(229, 'SRV-189', 'SU-020', 3, 210000.00),
(230, 'SRV-190', 'SU-031', 1, 62500.00),
(231, 'SRV-191', 'SU-042', 2, 110000.00),
(232, 'SRV-192', 'SU-053', 3, 142500.00),
(233, 'SRV-193', 'SU-004', 1, 40000.00),
(234, 'SRV-194', 'SU-015', 2, 65000.00),
(235, 'SRV-195', 'SU-026', 3, 75000.00),
(236, 'SRV-196', 'SU-037', 1, 17500.00),
(237, 'SRV-197', 'SU-048', 2, 20000.00),
(238, 'SRV-198', 'SU-059', 3, 277500.00),
(239, 'SRV-199', 'SU-010', 1, 85000.00),
(240, 'SRV-200', 'SU-021', 2, 155000.00);

-- --------------------------------------------------------

--
-- Table structure for table `item_servis`
--

CREATE TABLE `item_servis` (
  `kode` varchar(20) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `harga` decimal(12,2) NOT NULL,
  `stok` int(11) NOT NULL DEFAULT 0,
  `jenis` varchar(10) NOT NULL
) ;

--
-- Dumping data for table `item_servis`
--

INSERT INTO `item_servis` (`kode`, `nama`, `harga`, `stok`, `jenis`) VALUES
('JS-01', 'Ganti Oli', 30000.00, 0, 'JASA'),
('JS-02', 'Servis Rem', 40000.00, 0, 'JASA'),
('JS-03', 'Tune Up', 75000.00, 0, 'JASA'),
('JU-001', 'Jasa Uji 001', 30000.00, 0, 'JASA'),
('JU-002', 'Jasa Uji 002', 35000.00, 0, 'JASA'),
('JU-003', 'Jasa Uji 003', 40000.00, 0, 'JASA'),
('JU-004', 'Jasa Uji 004', 45000.00, 0, 'JASA'),
('JU-005', 'Jasa Uji 005', 50000.00, 0, 'JASA'),
('JU-006', 'Jasa Uji 006', 55000.00, 0, 'JASA'),
('JU-007', 'Jasa Uji 007', 60000.00, 0, 'JASA'),
('JU-008', 'Jasa Uji 008', 25000.00, 0, 'JASA'),
('JU-009', 'Jasa Uji 009', 30000.00, 0, 'JASA'),
('JU-010', 'Jasa Uji 010', 35000.00, 0, 'JASA'),
('JU-011', 'Jasa Uji 011', 40000.00, 0, 'JASA'),
('JU-012', 'Jasa Uji 012', 45000.00, 0, 'JASA'),
('JU-013', 'Jasa Uji 013', 50000.00, 0, 'JASA'),
('JU-014', 'Jasa Uji 014', 55000.00, 0, 'JASA'),
('JU-015', 'Jasa Uji 015', 60000.00, 0, 'JASA'),
('JU-016', 'Jasa Uji 016', 25000.00, 0, 'JASA'),
('JU-017', 'Jasa Uji 017', 30000.00, 0, 'JASA'),
('JU-018', 'Jasa Uji 018', 35000.00, 0, 'JASA'),
('JU-019', 'Jasa Uji 019', 40000.00, 0, 'JASA'),
('JU-020', 'Jasa Uji 020', 45000.00, 0, 'JASA'),
('JU-021', 'Jasa Uji 021', 50000.00, 0, 'JASA'),
('JU-022', 'Jasa Uji 022', 55000.00, 0, 'JASA'),
('JU-023', 'Jasa Uji 023', 60000.00, 0, 'JASA'),
('JU-024', 'Jasa Uji 024', 25000.00, 0, 'JASA'),
('JU-025', 'Jasa Uji 025', 30000.00, 0, 'JASA'),
('JU-026', 'Jasa Uji 026', 35000.00, 0, 'JASA'),
('JU-027', 'Jasa Uji 027', 40000.00, 0, 'JASA'),
('JU-028', 'Jasa Uji 028', 45000.00, 0, 'JASA'),
('JU-029', 'Jasa Uji 029', 50000.00, 0, 'JASA'),
('JU-030', 'Jasa Uji 030', 55000.00, 0, 'JASA'),
('JU-031', 'Jasa Uji 031', 60000.00, 0, 'JASA'),
('JU-032', 'Jasa Uji 032', 25000.00, 0, 'JASA'),
('JU-033', 'Jasa Uji 033', 30000.00, 0, 'JASA'),
('JU-034', 'Jasa Uji 034', 35000.00, 0, 'JASA'),
('JU-035', 'Jasa Uji 035', 40000.00, 0, 'JASA'),
('JU-036', 'Jasa Uji 036', 45000.00, 0, 'JASA'),
('JU-037', 'Jasa Uji 037', 50000.00, 0, 'JASA'),
('JU-038', 'Jasa Uji 038', 55000.00, 0, 'JASA'),
('JU-039', 'Jasa Uji 039', 60000.00, 0, 'JASA'),
('JU-040', 'Jasa Uji 040', 25000.00, 0, 'JASA'),
('SP-01', 'Oli Mesin', 55000.00, 16, 'SPAREPART'),
('SP-02', 'Kampas Rem', 40000.00, 13, 'SPAREPART'),
('SP-03', 'Busi', 25000.00, 26, 'SPAREPART'),
('SU-001', 'Sparepart Uji 001', 17500.00, 50, 'SPAREPART'),
('SU-002', 'Sparepart Uji 002', 25000.00, 44, 'SPAREPART'),
('SU-003', 'Sparepart Uji 003', 32500.00, 46, 'SPAREPART'),
('SU-004', 'Sparepart Uji 004', 40000.00, 48, 'SPAREPART'),
('SU-005', 'Sparepart Uji 005', 47500.00, 47, 'SPAREPART'),
('SU-006', 'Sparepart Uji 006', 55000.00, 48, 'SPAREPART'),
('SU-007', 'Sparepart Uji 007', 62500.00, 48, 'SPAREPART'),
('SU-008', 'Sparepart Uji 008', 70000.00, 44, 'SPAREPART'),
('SU-009', 'Sparepart Uji 009', 77500.00, 46, 'SPAREPART'),
('SU-010', 'Sparepart Uji 010', 85000.00, 48, 'SPAREPART'),
('SU-011', 'Sparepart Uji 011', 92500.00, 50, 'SPAREPART'),
('SU-012', 'Sparepart Uji 012', 10000.00, 46, 'SPAREPART'),
('SU-013', 'Sparepart Uji 013', 17500.00, 48, 'SPAREPART'),
('SU-014', 'Sparepart Uji 014', 25000.00, 44, 'SPAREPART'),
('SU-015', 'Sparepart Uji 015', 32500.00, 46, 'SPAREPART'),
('SU-016', 'Sparepart Uji 016', 40000.00, 49, 'SPAREPART'),
('SU-017', 'Sparepart Uji 017', 47500.00, 47, 'SPAREPART'),
('SU-018', 'Sparepart Uji 018', 55000.00, 46, 'SPAREPART'),
('SU-019', 'Sparepart Uji 019', 62500.00, 48, 'SPAREPART'),
('SU-020', 'Sparepart Uji 020', 70000.00, 44, 'SPAREPART'),
('SU-021', 'Sparepart Uji 021', 77500.00, 50, 'SPAREPART'),
('SU-022', 'Sparepart Uji 022', 85000.00, 49, 'SPAREPART'),
('SU-023', 'Sparepart Uji 023', 92500.00, 44, 'SPAREPART'),
('SU-024', 'Sparepart Uji 024', 10000.00, 46, 'SPAREPART'),
('SU-025', 'Sparepart Uji 025', 17500.00, 48, 'SPAREPART'),
('SU-026', 'Sparepart Uji 026', 25000.00, 44, 'SPAREPART'),
('SU-027', 'Sparepart Uji 027', 32500.00, 48, 'SPAREPART'),
('SU-028', 'Sparepart Uji 028', 40000.00, 49, 'SPAREPART'),
('SU-029', 'Sparepart Uji 029', 47500.00, 44, 'SPAREPART'),
('SU-030', 'Sparepart Uji 030', 55000.00, 46, 'SPAREPART'),
('SU-031', 'Sparepart Uji 031', 62500.00, 50, 'SPAREPART'),
('SU-032', 'Sparepart Uji 032', 70000.00, 47, 'SPAREPART'),
('SU-033', 'Sparepart Uji 033', 77500.00, 48, 'SPAREPART'),
('SU-034', 'Sparepart Uji 034', 85000.00, 48, 'SPAREPART'),
('SU-035', 'Sparepart Uji 035', 92500.00, 44, 'SPAREPART'),
('SU-036', 'Sparepart Uji 036', 10000.00, 46, 'SPAREPART'),
('SU-037', 'Sparepart Uji 037', 17500.00, 48, 'SPAREPART'),
('SU-038', 'Sparepart Uji 038', 25000.00, 47, 'SPAREPART'),
('SU-039', 'Sparepart Uji 039', 32500.00, 48, 'SPAREPART'),
('SU-040', 'Sparepart Uji 040', 40000.00, 48, 'SPAREPART'),
('SU-041', 'Sparepart Uji 041', 47500.00, 50, 'SPAREPART'),
('SU-042', 'Sparepart Uji 042', 55000.00, 46, 'SPAREPART'),
('SU-043', 'Sparepart Uji 043', 62500.00, 49, 'SPAREPART'),
('SU-044', 'Sparepart Uji 044', 70000.00, 47, 'SPAREPART'),
('SU-045', 'Sparepart Uji 045', 77500.00, 46, 'SPAREPART'),
('SU-046', 'Sparepart Uji 046', 85000.00, 48, 'SPAREPART'),
('SU-047', 'Sparepart Uji 047', 92500.00, 44, 'SPAREPART'),
('SU-048', 'Sparepart Uji 048', 10000.00, 46, 'SPAREPART'),
('SU-049', 'Sparepart Uji 049', 17500.00, 49, 'SPAREPART'),
('SU-050', 'Sparepart Uji 050', 25000.00, 47, 'SPAREPART'),
('SU-051', 'Sparepart Uji 051', 32500.00, 50, 'SPAREPART'),
('SU-052', 'Sparepart Uji 052', 40000.00, 48, 'SPAREPART'),
('SU-053', 'Sparepart Uji 053', 47500.00, 44, 'SPAREPART'),
('SU-054', 'Sparepart Uji 054', 55000.00, 48, 'SPAREPART'),
('SU-055', 'Sparepart Uji 055', 62500.00, 49, 'SPAREPART'),
('SU-056', 'Sparepart Uji 056', 70000.00, 44, 'SPAREPART'),
('SU-057', 'Sparepart Uji 057', 77500.00, 46, 'SPAREPART'),
('SU-058', 'Sparepart Uji 058', 85000.00, 48, 'SPAREPART'),
('SU-059', 'Sparepart Uji 059', 92500.00, 44, 'SPAREPART'),
('SU-060', 'Sparepart Uji 060', 10000.00, 48, 'SPAREPART');

-- --------------------------------------------------------

--
-- Table structure for table `pelanggan`
--

CREATE TABLE `pelanggan` (
  `id` int(11) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `no_hp` varchar(15) NOT NULL,
  `jenis` varchar(10) NOT NULL,
  `no_member` varchar(20) DEFAULT NULL
) ;

--
-- Dumping data for table `pelanggan`
--

INSERT INTO `pelanggan` (`id`, `nama`, `no_hp`, `jenis`, `no_member`) VALUES
(1, 'Budi Santoso', '081234567890', 'MEMBER', 'MBR-001'),
(2, 'Siti Aminah', '082345678901', 'REGULER', NULL),
(3, 'Andi Pratama', '083456789012', 'REGULER', NULL),
(4, 'Dewi Lestari', '084567890123', 'MEMBER', 'MBR-002'),
(5, 'Rudi Hartono', '085678901234', 'REGULER', NULL),
(6, 'Dara Rizky Kurniawati', '089442718200', 'MEMBER', 'MBR-003'),
(7, 'Pelanggan Uji 001', '081300000001', 'REGULER', NULL),
(8, 'Pelanggan Uji 002', '081300000002', 'REGULER', NULL),
(9, 'Pelanggan Uji 003', '081300000003', 'MEMBER', 'MBR-U003'),
(10, 'Pelanggan Uji 004', '081300000004', 'REGULER', NULL),
(11, 'Pelanggan Uji 005', '081300000005', 'REGULER', NULL),
(12, 'Pelanggan Uji 006', '081300000006', 'MEMBER', 'MBR-U006'),
(13, 'Pelanggan Uji 007', '081300000007', 'REGULER', NULL),
(14, 'Pelanggan Uji 008', '081300000008', 'REGULER', NULL),
(15, 'Pelanggan Uji 009', '081300000009', 'MEMBER', 'MBR-U009'),
(16, 'Pelanggan Uji 010', '081300000010', 'REGULER', NULL),
(17, 'Pelanggan Uji 011', '081300000011', 'REGULER', NULL),
(18, 'Pelanggan Uji 012', '081300000012', 'MEMBER', 'MBR-U012'),
(19, 'Pelanggan Uji 013', '081300000013', 'REGULER', NULL),
(20, 'Pelanggan Uji 014', '081300000014', 'REGULER', NULL),
(21, 'Pelanggan Uji 015', '081300000015', 'MEMBER', 'MBR-U015'),
(22, 'Pelanggan Uji 016', '081300000016', 'REGULER', NULL),
(23, 'Pelanggan Uji 017', '081300000017', 'REGULER', NULL),
(24, 'Pelanggan Uji 018', '081300000018', 'MEMBER', 'MBR-U018'),
(25, 'Pelanggan Uji 019', '081300000019', 'REGULER', NULL),
(26, 'Pelanggan Uji 020', '081300000020', 'REGULER', NULL),
(27, 'Pelanggan Uji 021', '081300000021', 'MEMBER', 'MBR-U021'),
(28, 'Pelanggan Uji 022', '081300000022', 'REGULER', NULL),
(29, 'Pelanggan Uji 023', '081300000023', 'REGULER', NULL),
(30, 'Pelanggan Uji 024', '081300000024', 'MEMBER', 'MBR-U024'),
(31, 'Pelanggan Uji 025', '081300000025', 'REGULER', NULL),
(32, 'Pelanggan Uji 026', '081300000026', 'REGULER', NULL),
(33, 'Pelanggan Uji 027', '081300000027', 'MEMBER', 'MBR-U027'),
(34, 'Pelanggan Uji 028', '081300000028', 'REGULER', NULL),
(35, 'Pelanggan Uji 029', '081300000029', 'REGULER', NULL),
(36, 'Pelanggan Uji 030', '081300000030', 'MEMBER', 'MBR-U030'),
(37, 'Pelanggan Uji 031', '081300000031', 'REGULER', NULL),
(38, 'Pelanggan Uji 032', '081300000032', 'REGULER', NULL),
(39, 'Pelanggan Uji 033', '081300000033', 'MEMBER', 'MBR-U033'),
(40, 'Pelanggan Uji 034', '081300000034', 'REGULER', NULL),
(41, 'Pelanggan Uji 035', '081300000035', 'REGULER', NULL),
(42, 'Pelanggan Uji 036', '081300000036', 'MEMBER', 'MBR-U036'),
(43, 'Pelanggan Uji 037', '081300000037', 'REGULER', NULL),
(44, 'Pelanggan Uji 038', '081300000038', 'REGULER', NULL),
(45, 'Pelanggan Uji 039', '081300000039', 'MEMBER', 'MBR-U039'),
(46, 'Pelanggan Uji 040', '081300000040', 'REGULER', NULL),
(47, 'Pelanggan Uji 041', '081300000041', 'REGULER', NULL),
(48, 'Pelanggan Uji 042', '081300000042', 'MEMBER', 'MBR-U042'),
(49, 'Pelanggan Uji 043', '081300000043', 'REGULER', NULL),
(50, 'Pelanggan Uji 044', '081300000044', 'REGULER', NULL),
(51, 'Pelanggan Uji 045', '081300000045', 'MEMBER', 'MBR-U045'),
(52, 'Pelanggan Uji 046', '081300000046', 'REGULER', NULL),
(53, 'Pelanggan Uji 047', '081300000047', 'REGULER', NULL),
(54, 'Pelanggan Uji 048', '081300000048', 'MEMBER', 'MBR-U048'),
(55, 'Pelanggan Uji 049', '081300000049', 'REGULER', NULL),
(56, 'Pelanggan Uji 050', '081300000050', 'REGULER', NULL),
(57, 'Pelanggan Uji 051', '081300000051', 'MEMBER', 'MBR-U051'),
(58, 'Pelanggan Uji 052', '081300000052', 'REGULER', NULL),
(59, 'Pelanggan Uji 053', '081300000053', 'REGULER', NULL),
(60, 'Pelanggan Uji 054', '081300000054', 'MEMBER', 'MBR-U054'),
(61, 'Pelanggan Uji 055', '081300000055', 'REGULER', NULL),
(62, 'Pelanggan Uji 056', '081300000056', 'REGULER', NULL),
(63, 'Pelanggan Uji 057', '081300000057', 'MEMBER', 'MBR-U057'),
(64, 'Pelanggan Uji 058', '081300000058', 'REGULER', NULL),
(65, 'Pelanggan Uji 059', '081300000059', 'REGULER', NULL),
(66, 'Pelanggan Uji 060', '081300000060', 'MEMBER', 'MBR-U060'),
(67, 'Pelanggan Uji 061', '081300000061', 'REGULER', NULL),
(68, 'Pelanggan Uji 062', '081300000062', 'REGULER', NULL),
(69, 'Pelanggan Uji 063', '081300000063', 'MEMBER', 'MBR-U063'),
(70, 'Pelanggan Uji 064', '081300000064', 'REGULER', NULL),
(71, 'Pelanggan Uji 065', '081300000065', 'REGULER', NULL),
(72, 'Pelanggan Uji 066', '081300000066', 'MEMBER', 'MBR-U066'),
(73, 'Pelanggan Uji 067', '081300000067', 'REGULER', NULL),
(74, 'Pelanggan Uji 068', '081300000068', 'REGULER', NULL),
(75, 'Pelanggan Uji 069', '081300000069', 'MEMBER', 'MBR-U069'),
(76, 'Pelanggan Uji 070', '081300000070', 'REGULER', NULL),
(77, 'Pelanggan Uji 071', '081300000071', 'REGULER', NULL),
(78, 'Pelanggan Uji 072', '081300000072', 'MEMBER', 'MBR-U072'),
(79, 'Pelanggan Uji 073', '081300000073', 'REGULER', NULL),
(80, 'Pelanggan Uji 074', '081300000074', 'REGULER', NULL),
(81, 'Pelanggan Uji 075', '081300000075', 'MEMBER', 'MBR-U075'),
(82, 'Pelanggan Uji 076', '081300000076', 'REGULER', NULL),
(83, 'Pelanggan Uji 077', '081300000077', 'REGULER', NULL),
(84, 'Pelanggan Uji 078', '081300000078', 'MEMBER', 'MBR-U078'),
(85, 'Pelanggan Uji 079', '081300000079', 'REGULER', NULL),
(86, 'Pelanggan Uji 080', '081300000080', 'REGULER', NULL),
(87, 'Pelanggan Uji 081', '081300000081', 'MEMBER', 'MBR-U081'),
(88, 'Pelanggan Uji 082', '081300000082', 'REGULER', NULL),
(89, 'Pelanggan Uji 083', '081300000083', 'REGULER', NULL),
(90, 'Pelanggan Uji 084', '081300000084', 'MEMBER', 'MBR-U084'),
(91, 'Pelanggan Uji 085', '081300000085', 'REGULER', NULL),
(92, 'Pelanggan Uji 086', '081300000086', 'REGULER', NULL),
(93, 'Pelanggan Uji 087', '081300000087', 'MEMBER', 'MBR-U087'),
(94, 'Pelanggan Uji 088', '081300000088', 'REGULER', NULL),
(95, 'Pelanggan Uji 089', '081300000089', 'REGULER', NULL),
(96, 'Pelanggan Uji 090', '081300000090', 'MEMBER', 'MBR-U090'),
(97, 'Pelanggan Uji 091', '081300000091', 'REGULER', NULL),
(98, 'Pelanggan Uji 092', '081300000092', 'REGULER', NULL),
(99, 'Pelanggan Uji 093', '081300000093', 'MEMBER', 'MBR-U093'),
(100, 'Pelanggan Uji 094', '081300000094', 'REGULER', NULL),
(101, 'Pelanggan Uji 095', '081300000095', 'REGULER', NULL),
(102, 'Pelanggan Uji 096', '081300000096', 'MEMBER', 'MBR-U096'),
(103, 'Pelanggan Uji 097', '081300000097', 'REGULER', NULL),
(104, 'Pelanggan Uji 098', '081300000098', 'REGULER', NULL),
(105, 'Pelanggan Uji 099', '081300000099', 'MEMBER', 'MBR-U099'),
(106, 'Pelanggan Uji 100', '081300000100', 'REGULER', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `petugas`
--

CREATE TABLE `petugas` (
  `id` int(11) NOT NULL,
  `username` varchar(30) NOT NULL,
  `password` varchar(100) NOT NULL,
  `nama` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `petugas`
--

INSERT INTO `petugas` (`id`, `username`, `password`, `nama`) VALUES
(1, 'admin', 'admin123', 'Admin Bengkel'),
(2, 'kasir1', 'kasir123', 'Kasir 1');

-- --------------------------------------------------------

--
-- Table structure for table `servis`
--

CREATE TABLE `servis` (
  `no` varchar(20) NOT NULL,
  `tanggal` date NOT NULL,
  `status` varchar(10) NOT NULL DEFAULT 'PROSES',
  `id_pelanggan` int(11) NOT NULL,
  `id_petugas` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `servis`
--

INSERT INTO `servis` (`no`, `tanggal`, `status`, `id_pelanggan`, `id_petugas`) VALUES
('SRV-001', '2026-12-10', 'SELESAI', 1, 1),
('SRV-002', '2026-12-12', 'SELESAI', 2, 1),
('SRV-003', '2026-12-15', 'PROSES', 4, 1),
('SRV-004', '2026-12-22', 'BATAL', 1, 1),
('SRV-005', '2026-12-22', 'PROSES', 1, 1),
('SRV-006', '2026-12-22', 'BATAL', 1, 1),
('SRV-101', '2026-10-02', 'PROSES', 14, 1),
('SRV-102', '2026-10-03', 'SELESAI', 21, 1),
('SRV-103', '2026-10-04', 'PROSES', 28, 1),
('SRV-104', '2026-10-05', 'SELESAI', 35, 1),
('SRV-105', '2026-10-06', 'PROSES', 42, 1),
('SRV-106', '2026-10-07', 'SELESAI', 49, 1),
('SRV-107', '2026-10-08', 'PROSES', 56, 1),
('SRV-108', '2026-10-09', 'SELESAI', 63, 1),
('SRV-109', '2026-10-10', 'PROSES', 70, 1),
('SRV-110', '2026-10-11', 'BATAL', 77, 1),
('SRV-111', '2026-10-12', 'PROSES', 84, 1),
('SRV-112', '2026-10-13', 'SELESAI', 91, 1),
('SRV-113', '2026-10-14', 'PROSES', 98, 1),
('SRV-114', '2026-10-15', 'SELESAI', 105, 1),
('SRV-115', '2026-10-16', 'PROSES', 12, 1),
('SRV-116', '2026-10-17', 'SELESAI', 19, 1),
('SRV-117', '2026-10-18', 'PROSES', 26, 1),
('SRV-118', '2026-10-19', 'SELESAI', 33, 1),
('SRV-119', '2026-10-20', 'PROSES', 40, 1),
('SRV-120', '2026-10-21', 'BATAL', 47, 1),
('SRV-121', '2026-10-22', 'PROSES', 54, 1),
('SRV-122', '2026-10-23', 'SELESAI', 61, 1),
('SRV-123', '2026-10-24', 'PROSES', 68, 1),
('SRV-124', '2026-10-25', 'SELESAI', 75, 1),
('SRV-125', '2026-10-26', 'PROSES', 82, 1),
('SRV-126', '2026-10-27', 'SELESAI', 89, 1),
('SRV-127', '2026-10-28', 'PROSES', 96, 1),
('SRV-128', '2026-10-29', 'SELESAI', 103, 1),
('SRV-129', '2026-10-30', 'PROSES', 10, 1),
('SRV-130', '2026-10-31', 'BATAL', 17, 1),
('SRV-131', '2026-11-01', 'PROSES', 24, 1),
('SRV-132', '2026-11-02', 'SELESAI', 31, 1),
('SRV-133', '2026-11-03', 'PROSES', 38, 1),
('SRV-134', '2026-11-04', 'SELESAI', 45, 1),
('SRV-135', '2026-11-05', 'PROSES', 52, 1),
('SRV-136', '2026-11-06', 'SELESAI', 59, 1),
('SRV-137', '2026-11-07', 'PROSES', 66, 1),
('SRV-138', '2026-11-08', 'SELESAI', 73, 1),
('SRV-139', '2026-11-09', 'PROSES', 80, 1),
('SRV-140', '2026-11-10', 'BATAL', 87, 1),
('SRV-141', '2026-11-11', 'PROSES', 94, 1),
('SRV-142', '2026-11-12', 'SELESAI', 101, 1),
('SRV-143', '2026-11-13', 'PROSES', 8, 1),
('SRV-144', '2026-11-14', 'SELESAI', 15, 1),
('SRV-145', '2026-11-15', 'PROSES', 22, 1),
('SRV-146', '2026-11-16', 'SELESAI', 29, 1),
('SRV-147', '2026-11-17', 'PROSES', 36, 1),
('SRV-148', '2026-11-18', 'SELESAI', 43, 1),
('SRV-149', '2026-11-19', 'PROSES', 50, 1),
('SRV-150', '2026-11-20', 'BATAL', 57, 1),
('SRV-151', '2026-11-21', 'PROSES', 64, 1),
('SRV-152', '2026-11-22', 'SELESAI', 71, 1),
('SRV-153', '2026-11-23', 'PROSES', 78, 1),
('SRV-154', '2026-11-24', 'SELESAI', 85, 1),
('SRV-155', '2026-11-25', 'PROSES', 92, 1),
('SRV-156', '2026-11-26', 'SELESAI', 99, 1),
('SRV-157', '2026-11-27', 'PROSES', 106, 1),
('SRV-158', '2026-11-28', 'SELESAI', 13, 1),
('SRV-159', '2026-11-29', 'PROSES', 20, 1),
('SRV-160', '2026-11-30', 'BATAL', 27, 1),
('SRV-161', '2026-12-01', 'PROSES', 34, 1),
('SRV-162', '2026-12-02', 'SELESAI', 41, 1),
('SRV-163', '2026-12-03', 'PROSES', 48, 1),
('SRV-164', '2026-12-04', 'SELESAI', 55, 1),
('SRV-165', '2026-12-05', 'PROSES', 62, 1),
('SRV-166', '2026-12-06', 'SELESAI', 69, 1),
('SRV-167', '2026-12-07', 'PROSES', 76, 1),
('SRV-168', '2026-12-08', 'SELESAI', 83, 1),
('SRV-169', '2026-12-09', 'PROSES', 90, 1),
('SRV-170', '2026-12-10', 'BATAL', 97, 1),
('SRV-171', '2026-12-11', 'PROSES', 104, 1),
('SRV-172', '2026-12-12', 'SELESAI', 11, 1),
('SRV-173', '2026-12-13', 'PROSES', 18, 1),
('SRV-174', '2026-12-14', 'SELESAI', 25, 1),
('SRV-175', '2026-12-15', 'PROSES', 32, 1),
('SRV-176', '2026-12-16', 'SELESAI', 39, 1),
('SRV-177', '2026-12-17', 'PROSES', 46, 1),
('SRV-178', '2026-12-18', 'SELESAI', 53, 1),
('SRV-179', '2026-12-19', 'PROSES', 60, 1),
('SRV-180', '2026-10-01', 'BATAL', 67, 1),
('SRV-181', '2026-10-02', 'PROSES', 74, 1),
('SRV-182', '2026-10-03', 'SELESAI', 81, 1),
('SRV-183', '2026-10-04', 'PROSES', 88, 1),
('SRV-184', '2026-10-05', 'SELESAI', 95, 1),
('SRV-185', '2026-10-06', 'PROSES', 102, 1),
('SRV-186', '2026-10-07', 'SELESAI', 9, 1),
('SRV-187', '2026-10-08', 'PROSES', 16, 1),
('SRV-188', '2026-10-09', 'SELESAI', 23, 1),
('SRV-189', '2026-10-10', 'PROSES', 30, 1),
('SRV-190', '2026-10-11', 'BATAL', 37, 1),
('SRV-191', '2026-10-12', 'PROSES', 44, 1),
('SRV-192', '2026-10-13', 'SELESAI', 51, 1),
('SRV-193', '2026-10-14', 'PROSES', 58, 1),
('SRV-194', '2026-10-15', 'SELESAI', 65, 1),
('SRV-195', '2026-10-16', 'PROSES', 72, 1),
('SRV-196', '2026-10-17', 'SELESAI', 79, 1),
('SRV-197', '2026-10-18', 'PROSES', 86, 1),
('SRV-198', '2026-10-19', 'SELESAI', 93, 1),
('SRV-199', '2026-10-20', 'PROSES', 100, 1),
('SRV-200', '2026-10-21', 'BATAL', 7, 1);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `detail_servis`
--
ALTER TABLE `detail_servis`
  ADD PRIMARY KEY (`id`),
  ADD KEY `no_servis` (`no_servis`),
  ADD KEY `kode_item` (`kode_item`);

--
-- Indexes for table `item_servis`
--
ALTER TABLE `item_servis`
  ADD PRIMARY KEY (`kode`);

--
-- Indexes for table `pelanggan`
--
ALTER TABLE `pelanggan`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `petugas`
--
ALTER TABLE `petugas`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- Indexes for table `servis`
--
ALTER TABLE `servis`
  ADD PRIMARY KEY (`no`),
  ADD KEY `id_pelanggan` (`id_pelanggan`),
  ADD KEY `id_petugas` (`id_petugas`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `detail_servis`
--
ALTER TABLE `detail_servis`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=241;

--
-- AUTO_INCREMENT for table `pelanggan`
--
ALTER TABLE `pelanggan`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `petugas`
--
ALTER TABLE `petugas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `detail_servis`
--
ALTER TABLE `detail_servis`
  ADD CONSTRAINT `detail_servis_ibfk_1` FOREIGN KEY (`no_servis`) REFERENCES `servis` (`no`),
  ADD CONSTRAINT `detail_servis_ibfk_2` FOREIGN KEY (`kode_item`) REFERENCES `item_servis` (`kode`);

--
-- Constraints for table `servis`
--
ALTER TABLE `servis`
  ADD CONSTRAINT `servis_ibfk_1` FOREIGN KEY (`id_pelanggan`) REFERENCES `pelanggan` (`id`),
  ADD CONSTRAINT `servis_ibfk_2` FOREIGN KEY (`id_petugas`) REFERENCES `petugas` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
