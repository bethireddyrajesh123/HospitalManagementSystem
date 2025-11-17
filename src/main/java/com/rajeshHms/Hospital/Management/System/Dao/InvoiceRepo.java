package com.rajeshHms.Hospital.Management.System.Dao;

import com.rajeshHms.Hospital.Management.System.Model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepo extends JpaRepository<Invoice, Long>{
}
