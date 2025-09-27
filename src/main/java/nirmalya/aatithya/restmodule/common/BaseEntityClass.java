/**
 *  Defines the dummy entity  for Stored Procedure. 
 */
package nirmalya.aatithya.restmodule.common;

import java.io.IOException;
import java.math.BigInteger;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedStoredProcedureQueries;
import javax.persistence.NamedStoredProcedureQuery;
import javax.persistence.ParameterMode;
import javax.persistence.StoredProcedureParameter;
import com.fasterxml.jackson.databind.ObjectMapper;

@Entity

@NamedStoredProcedureQueries({

		@NamedStoredProcedureQuery(name = "get_patient_all_lab_request_list_api", procedureName = "get_patient_all_lab_request_list_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pageno", type = Integer.class) }),

		@NamedStoredProcedureQuery(name = "get_patient_all_medicine_request_list_api", procedureName = "get_patient_all_medicine_request_list_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pageno", type = Integer.class) }),

		@NamedStoredProcedureQuery(name = "delete_medicine_reminder_byid", procedureName = "delete_medicine_reminder_byid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "reminderid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "check_aadhar_id_exists", procedureName = "check_aadhar_id_exists", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhaar", type = String.class) }),
		@NamedStoredProcedureQuery(name = "get_all_mother_count", procedureName = "get_all_mother_count", parameters = {}),
		// Bpo

		@NamedStoredProcedureQuery(name = "bpo_dashboard_count_test_details", procedureName = "bpo_dashboard_count_test_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class) }),

		@NamedStoredProcedureQuery(name = "bpo_dashboard_aggrid_details", procedureName = "bpo_dashboard_aggrid_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class) }),

		@NamedStoredProcedureQuery(name = "bpo_organisation_autosearch", procedureName = "bpo_organisation_autosearch", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "searchValue", type = String.class) }),

		@NamedStoredProcedureQuery(name = "bpo_add_details", procedureName = "bpo_add_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getRegdno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getPatName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getOwnName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getPatMob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getRevenueid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getTime", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getRemarks", type = String.class) }),

		@NamedStoredProcedureQuery(name = "bpo_dashboard_view", procedureName = "bpo_dashboard_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "callcenter_view_details", procedureName = "callcenter_view_details", parameters = {}),

		@NamedStoredProcedureQuery(name = "callcenter_patient_information", procedureName = "callcenter_patient_information", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "apptid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "callcenter_patient_wise_view", procedureName = "callcenter_patient_wise_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "apptid", type = String.class) }),
		// Test Wise Dashboard

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_healthcheckup_highrisk", procedureName = "dm_dashboard_total_healthcheckup_highrisk", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_healthcheckup_highrisk_drilldown", procedureName = "dm_dashboard_total_healthcheckup_highrisk_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_healthcheckup_highrisk_aggrid", procedureName = "dm_dashboard_total_healthcheckup_highrisk_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_view_patientdetails_month", procedureName = "dm_dashboard_view_patientdetails_month", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "beforeDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "afterDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_view_patientdetails_totaltested", procedureName = "dm_dashboard_view_patientdetails_totaltested", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "beforeDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "afterDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_view_patientdetails_normal", procedureName = "dm_dashboard_view_patientdetails_normal", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "beforeDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "afterDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_view_patientdetails_bothscrngchkup", procedureName = "dm_dashboard_view_patientdetails_bothscrngchkup", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "beforeDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "afterDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_view_patientdetails_highrisk", procedureName = "dm_dashboard_view_patientdetails_highrisk", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "beforeDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "afterDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_view_patientdetails_screening", procedureName = "dm_dashboard_view_patientdetails_screening", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "beforeDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "afterDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_view_patientdetails_checkup", procedureName = "dm_dashboard_view_patientdetails_checkup", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "beforeDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "afterDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_view_patientdetails_todayregd", procedureName = "dm_dashboard_view_patientdetails_todayregd", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_test_detailss_after", procedureName = "dm_dashboard_count_test_detailss_after", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_test_tested_after", procedureName = "dm_dashboard_count_test_tested_after", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_test_normals_after", procedureName = "dm_dashboard_count_test_normals_after", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_test_bothscrngchkup_after", procedureName = "dm_dashboard_count_test_bothscrngchkup_after", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_test_highrisk_after", procedureName = "dm_dashboard_count_test_highrisk_after", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_test_todayregd_after", procedureName = "dm_dashboard_count_test_todayregd_after", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_screening_after", procedureName = "dm_dashboard_count_screening_after", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_checkup_after", procedureName = "dm_dashboard_count_checkup_after", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "user_month_onchange_list", procedureName = "user_month_onchange_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "yearId", type = Integer.class) }),
		@NamedStoredProcedureQuery(name = "user_year_list", procedureName = "user_year_list", parameters = {}),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_total_all", procedureName = "dm_dashboard_count_total_all", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_tested_all", procedureName = "dm_dashboard_count_tested_all", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_normal_all", procedureName = "dm_dashboard_count_normal_all", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_bothscreening_all", procedureName = "dm_dashboard_count_bothscreening_all", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_highrisk_all", procedureName = "dm_dashboard_count_highrisk_all", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_today_all", procedureName = "dm_dashboard_count_today_all", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_screening_all", procedureName = "dm_dashboard_count_screening_all", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_chkup_all", procedureName = "dm_dashboard_count_chkup_all", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_view_patientdetails_year", procedureName = "dm_dashboard_view_patientdetails_year", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "user_month_list", procedureName = "user_month_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_TotalRegYear", procedureName = "dm_dashboard_count_TotalRegYear", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_test_year", procedureName = "dm_dashboard_count_test_year", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_normalYear", procedureName = "dm_dashboard_count_normalYear", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_BothScreeningYear", procedureName = "dm_dashboard_count_BothScreeningYear", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_highriskyear", procedureName = "dm_dashboard_count_highriskyear", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_TodayRegYear", procedureName = "dm_dashboard_count_TodayRegYear", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_ScreeningYear", procedureName = "dm_dashboard_count_ScreeningYear", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_ChkupYear", procedureName = "dm_dashboard_count_ChkupYear", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_dehydration_drilldown", procedureName = "dm_dashboard_dehydration_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_dehydration_aggrid", procedureName = "dm_dashboard_dehydration_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_malnutrition_drilldown", procedureName = "dm_dashboard_malnutrition_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_malnutrition_aggrid", procedureName = "dm_dashboard_malnutrition_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_myeloma_drilldown", procedureName = "dm_dashboard_myeloma_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_myeloma_aggrid", procedureName = "dm_dashboard_myeloma_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_sugar_drilldown", procedureName = "dm_dashboard_sugar_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_sugar_aggrid", procedureName = "dm_dashboard_sugar_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_thyroid_drilldown", procedureName = "dm_dashboard_total_thyroid_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_total_thyroid_aggrid", procedureName = "dm_dashboard_total_thyroid_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_liver_drilldown", procedureName = "dm_dashboard_total_liver_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_liver_aggrid", procedureName = "dm_dashboard_total_liver_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_kidney_drilldown", procedureName = "dm_dashboard_total_kidney_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_kidney_aggrid", procedureName = "dm_dashboard_total_kidney_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_heart_disease_drilldown", procedureName = "dm_dashboard_total_heart_disease_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_heart_disease_aggrid", procedureName = "dm_dashboard_total_heart_disease_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_coronary_drilldown", procedureName = "dm_dashboard_total_coronary_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_coronary_aggrid", procedureName = "dm_dashboard_total_coronary_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_cardiovascular_drilldown", procedureName = "dm_dashboard_total_cardiovascular_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_cardiovascular_aggrid", procedureName = "dm_dashboard_total_cardiovascular_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_bmi_drilldown", procedureName = "dm_dashboard_total_bmi_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_bmi_aggrid", procedureName = "dm_dashboard_total_bmi_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_bp_drilldown", procedureName = "dm_dashboard_total_bp_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_bp_aggrid", procedureName = "dm_dashboard_total_bp_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_top_trending_disease_drilldown", procedureName = "dm_dashboard_top_trending_disease_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_top_trending_disease_aggrid", procedureName = "dm_dashboard_top_trending_disease_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_health_checkup_drilldown", procedureName = "dm_dashboard_testwise_health_checkup_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_health_checkup_aggrid", procedureName = "dm_dashboard_testwise_health_checkup_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_highrisk_location_wise_drilldown", procedureName = "dm_dashboard_highrisk_location_wise_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_highriskdata_aggrid", procedureName = "dm_dashboard_highriskdata_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_disease_male_female_drilldown", procedureName = "dm_dashboard_disease_male_female_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "gender1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_disease_male_female_aggrid", procedureName = "dm_dashboard_disease_male_female_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_areawise_patientno_drilldown", procedureName = "dm_dashboard_areawise_patientno_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_areawise_patientno_aggrid", procedureName = "dm_dashboard_areawise_patientno_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_age_wise_healthchkup_drilldown", procedureName = "dm_dashboard_age_wise_healthchkup_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_agewise_status_aggrid", procedureName = "dm_dashboard_agewise_status_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		/////////// Test Wise///////////

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_createnine", procedureName = "dm_dashboard_testwise_createnine", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_createnine_drilldown", procedureName = "dm_dashboard_testwise_createnine_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_createnine_aggrid", procedureName = "dm_dashboard_testwise_createnine_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_urea", procedureName = "dm_dashboard_testwise_urea", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_urea_drilldown", procedureName = "dm_dashboard_testwise_urea_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_urea_aggrid", procedureName = "dm_dashboard_testwise_urea_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_uricacid", procedureName = "dm_dashboard_testwise_uricacid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_uricacid_drilldown", procedureName = "dm_dashboard_testwise_uricacid_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_uricacid_aggrid", procedureName = "dm_dashboard_testwise_uricacid_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_bun", procedureName = "dm_dashboard_testwise_bun", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_bun_drilldown", procedureName = "dm_dashboard_testwise_bun_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_bun_aggrid", procedureName = "dm_dashboard_testwise_bun_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_egfr", procedureName = "dm_dashboard_testwise_egfr", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_egfr_drilldown", procedureName = "dm_dashboard_testwise_egfr_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_egfr_aggrid", procedureName = "dm_dashboard_testwise_egfr_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_albumin", procedureName = "dm_dashboard_testwise_albumin", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_albumin_drilldown", procedureName = "dm_dashboard_testwise_albumin_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_albumin_aggrid", procedureName = "dm_dashboard_testwise_albumin_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_alkaline", procedureName = "dm_dashboard_testwise_alkaline", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_alkaline_drilldown", procedureName = "dm_dashboard_testwise_alkaline_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_alkaline_aggrid", procedureName = "dm_dashboard_testwise_alkaline_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_indirectbilirubin", procedureName = "dm_dashboard_testwise_indirectbilirubin", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_indirectbilirubin_drilldown", procedureName = "dm_dashboard_testwise_indirectbilirubin_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_indirectbilirubin_aggrid", procedureName = "dm_dashboard_testwise_indirectbilirubin_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_directbilirubin", procedureName = "dm_dashboard_testwise_directbilirubin", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_directbilirubin_drilldown", procedureName = "dm_dashboard_testwise_directbilirubin_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_directbilirubin_aggrid", procedureName = "dm_dashboard_testwise_directbilirubin_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_bilirubin", procedureName = "dm_dashboard_testwise_bilirubin", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_bilirubin_drilldown", procedureName = "dm_dashboard_testwise_bilirubin_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_bilirubin_aggrid", procedureName = "dm_dashboard_testwise_bilirubin_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_ast", procedureName = "dm_dashboard_testwise_ast", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_ast_drilldown", procedureName = "dm_dashboard_testwise_ast_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_ast_aggrid", procedureName = "dm_dashboard_testwise_ast_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_alt", procedureName = "dm_dashboard_testwise_alt", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_alt_drilldown", procedureName = "dm_dashboard_testwise_alt_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_alt_aggrid", procedureName = "dm_dashboard_testwise_alt_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_agratio", procedureName = "dm_dashboard_testwise_agratio", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_agratio_drilldown", procedureName = "dm_dashboard_testwise_agratio_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_agratio_aggrid", procedureName = "dm_dashboard_testwise_agratio_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_protein", procedureName = "dm_dashboard_testwise_protein", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_protein_drilldown", procedureName = "dm_dashboard_testwise_protein_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_protein_aggrid", procedureName = "dm_dashboard_testwise_protein_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_globulin", procedureName = "dm_dashboard_testwise_globulin", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_globulin_drilldown", procedureName = "dm_dashboard_testwise_globulin_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_globulin_aggrid", procedureName = "dm_dashboard_testwise_globulin_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_cholesterol", procedureName = "dm_dashboard_testwise_cholesterol", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_cholesterol_drilldown", procedureName = "dm_dashboard_testwise_cholesterol_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_cholesterol_aggrid", procedureName = "dm_dashboard_testwise_cholesterol_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_triglycerides", procedureName = "dm_dashboard_testwise_triglycerides", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_triglycerides_drilldown", procedureName = "dm_dashboard_testwise_triglycerides_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_triglycerides_aggrid", procedureName = "dm_dashboard_testwise_triglycerides_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_vldl", procedureName = "dm_dashboard_testwise_vldl", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_vldl_drilldown", procedureName = "dm_dashboard_testwise_vldl_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_vldl_aggrid", procedureName = "dm_dashboard_testwise_vldl_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_sodium", procedureName = "dm_dashboard_testwise_sodium", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_sodium_drilldown", procedureName = "dm_dashboard_testwise_sodium_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_sodium_aggrid", procedureName = "dm_dashboard_testwise_sodium_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_potasium", procedureName = "dm_dashboard_testwise_potasium", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_potasium_drilldown", procedureName = "dm_dashboard_testwise_potasium_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_potasium_aggrid", procedureName = "dm_dashboard_testwise_potasium_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_chloride", procedureName = "dm_dashboard_testwise_chloride", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_chloride_drilldown", procedureName = "dm_dashboard_testwise_chloride_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_chloride_aggrid", procedureName = "dm_dashboard_testwise_chloride_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_calcium", procedureName = "dm_dashboard_testwise_calcium", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_calcium_drilldown", procedureName = "dm_dashboard_testwise_calcium_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_calcium_aggrid", procedureName = "dm_dashboard_testwise_calcium_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_magnesium", procedureName = "dm_dashboard_testwise_magnesium", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_magnesium_drilldown", procedureName = "dm_dashboard_testwise_magnesium_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_magnesium_aggrid", procedureName = "dm_dashboard_testwise_magnesium_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_phosphorus", procedureName = "dm_dashboard_testwise_phosphorus", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_phosphorus_drilldown", procedureName = "dm_dashboard_testwise_phosphorus_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_phosphorus_aggrid", procedureName = "dm_dashboard_testwise_phosphorus_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_hemoglobin", procedureName = "dm_dashboard_testwise_hemoglobin", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_hemoglobin_drilldown", procedureName = "dm_dashboard_testwise_hemoglobin_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_hemoglobin_aggrid", procedureName = "dm_dashboard_testwise_hemoglobin_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_rbc", procedureName = "dm_dashboard_testwise_rbc", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_rbc_drilldown", procedureName = "dm_dashboard_testwise_rbc_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_rbc_aggrid", procedureName = "dm_dashboard_testwise_rbc_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_pcv", procedureName = "dm_dashboard_testwise_pcv", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_pcv_drilldown", procedureName = "dm_dashboard_testwise_pcv_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_pcv_aggrid", procedureName = "dm_dashboard_testwise_pcv_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_mcv", procedureName = "dm_dashboard_testwise_mcv", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_mcv_drilldown", procedureName = "dm_dashboard_testwise_mcv_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_mcv_aggrid", procedureName = "dm_dashboard_testwise_mcv_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_mch", procedureName = "dm_dashboard_testwise_mch", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_mch_drilldown", procedureName = "dm_dashboard_testwise_mch_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_mch_aggrid", procedureName = "dm_dashboard_testwise_mch_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_mchc", procedureName = "dm_dashboard_testwise_mchc", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_mchc_drilldown", procedureName = "dm_dashboard_testwise_mchc_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_mchc_aggrid", procedureName = "dm_dashboard_testwise_mchc_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_sugar", procedureName = "dm_dashboard_testwise_sugar", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_sugar_drilldown", procedureName = "dm_dashboard_testwise_sugar_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_sugar_aggrid", procedureName = "dm_dashboard_testwise_sugar_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_bloodpressure", procedureName = "dm_dashboard_testwise_bloodpressure", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_bloodpressure_drilldown", procedureName = "dm_dashboard_testwise_bloodpressure_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_bloodpressure_aggrid", procedureName = "dm_dashboard_testwise_bloodpressure_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_bmi", procedureName = "dm_dashboard_testwise_bmi", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_bmi_drilldown", procedureName = "dm_dashboard_testwise_bmi_drilldown", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_bmi_aggrid", procedureName = "dm_dashboard_testwise_bmi_aggrid", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		// Test Wise Dashboard

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_bp_testwise", procedureName = "dm_dashboard_total_bp_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_bp_drilldown_testwise", procedureName = "dm_dashboard_total_bp_drilldown_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_dehydration_disease_testwise", procedureName = "dm_dashboard_total_dehydration_disease_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_malnutrition_disease_testwise", procedureName = "dm_dashboard_total_malnutrition_disease_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_malnutrition_drilldown_testwise", procedureName = "dm_dashboard_malnutrition_drilldown_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_heart_myeloma_disease_testwise", procedureName = "dm_dashboard_total_heart_myeloma_disease_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_myeloma_drilldown_testwise", procedureName = "dm_dashboard_myeloma_drilldown_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_liver_disease_testwise", procedureName = "dm_dashboard_liver_disease_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_liver_drilldown_testwise", procedureName = "dm_dashboard_total_liver_drilldown_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_heart_kidney_disease_testwise", procedureName = "dm_dashboard_total_heart_kidney_disease_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_coronary_drilldown_testwise", procedureName = "dm_dashboard_total_coronary_drilldown_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_diseasewise_total_testwise", procedureName = "dm_dashboard_diseasewise_total_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_testwise_health_checkup_drilldown_testwise", procedureName = "dm_dashboard_testwise_health_checkup_drilldown_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_disease_trand_testwise", procedureName = "dm_dashboard_disease_trand_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_top_trending_disease_drilldown_testwise", procedureName = "dm_dashboard_top_trending_disease_drilldown_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_genderwise_diseasenm_testwise", procedureName = "dm_dashboard_genderwise_diseasenm_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_disease_male_female_drilldown_testwise", procedureName = "dm_dashboard_disease_male_female_drilldown_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "gender1", type = String.class) }),
// For Dm disease

		@NamedStoredProcedureQuery(name = "dm_ashboard_total_coronary_heart_disease", procedureName = "dm_ashboard_total_coronary_heart_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_ashboard_total_heart_disease", procedureName = "dm_ashboard_total_heart_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_heart_kidney_disease", procedureName = "dm_dashboard_total_heart_kidney_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_thyroid_disease", procedureName = "dm_dashboard_total_thyroid_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_bp_disease", procedureName = "dm_dashboard_total_bp_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_bmi_disease", procedureName = "dm_dashboard_total_bmi_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
// Dm Dashboard Drilldown

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_hlthchkup_status_drilldown", procedureName = "dm_dashboard_total_hlthchkup_status_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "gender1", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_hlthchkup_diseasewise_drilldown", procedureName = "dm_dashboard_total_hlthchkup_diseasewise_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_total_hlthchkup_status_aggrid", procedureName = "dm_dashboard_total_hlthchkup_status_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		// --------------------
		@NamedStoredProcedureQuery(name = "dm_dashboard_highrisk_location_drilldown", procedureName = "dm_dashboard_highrisk_location_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_highrisk_location_aggrid", procedureName = "dm_dashboard_highrisk_location_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),
		// ---------------------

		@NamedStoredProcedureQuery(name = "dm_dashboard_genderwise_patient_drilldown", procedureName = "dm_dashboard_genderwise_patient_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_genderwise_patient_aggrid", procedureName = "dm_dashboard_genderwise_patient_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_malnutrition_disease", procedureName = "dm_dashboard_total_malnutrition_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_dehydration_disease", procedureName = "dm_dashboard_total_dehydration_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_genderwise_sidenav", procedureName = "dm_dashboard_genderwise_sidenav", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "diease", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_highriskdata_sidenav", procedureName = "dm_dashboard_highriskdata_sidenav", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "diease", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_agewise_sidenavs", procedureName = "dm_dashboard_agewise_sidenavs", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "diease", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_areawise_sidenav", procedureName = "dm_dashboard_areawise_sidenav", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "diease", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_age_wise_sideNav", procedureName = "dm_dashboard_age_wise_sideNav", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "diease", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_genderwise_patient_drilldown_sidenav", procedureName = "dm_dashboard_genderwise_patient_drilldown_sidenav", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_heart_sugar_disease", procedureName = "dm_dashboard_total_heart_sugar_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_total_heart_myeloma_disease", procedureName = "dm_dashboard_total_heart_myeloma_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_view_patientDetails", procedureName = "dm_dashboard_view_patientDetails", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		/*
		 * dm dashboard by satabdee
		 */
		@NamedStoredProcedureQuery(name = "dm_dashboard_view_count", procedureName = "dm_dashboard_view_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_get_idd", procedureName = "dm_dashboard_get_idd", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "collectorid", type = String.class) }),

// FOR DM DASHBOARD

		@NamedStoredProcedureQuery(name = "dm_dashboard_genderwise_patientno", procedureName = "dm_dashboard_genderwise_patientno", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_areawise_patientno", procedureName = "dm_dashboard_areawise_patientno", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_agewise_healthcheckup", procedureName = "dm_dashboard_agewise_healthcheckup", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_genderwise_diseasenm", procedureName = "dm_dashboard_genderwise_diseasenm", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_areawise_highrisk_dm", procedureName = "dm_dashboard_areawise_highrisk_dm", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_checkup_status", procedureName = "dm_dashboard_checkup_status", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_areawise_highrisk", procedureName = "dm_dashboard_areawise_highrisk", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_diseasewise_total", procedureName = "dm_dashboard_diseasewise_total", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_disease_trand", procedureName = "dm_dashboard_disease_trand", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_disease_list", procedureName = "dm_dashboard_disease_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_areawise_body_analyzer", procedureName = "dm_dashboard_areawise_body_analyzer", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "diease", type = String.class) }),

		/*
		 * @NamedStoredProcedureQuery(name = "dm_dashboard_view_patientdetails",
		 * procedureName = "dm_dashboard_view_patientdetails", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type =
		 * String.class) }),
		 */

		// for cm_dashboard

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_test_details", procedureName = "dm_dashboard_count_test_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		/*
		 * @NamedStoredProcedureQuery(name = "dm_dashboard_count_test_normal",
		 * procedureName = "dm_dashboard_count_test_normal", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type =
		 * String.class)}),
		 */
		@NamedStoredProcedureQuery(name = "dm_dashboard_count_test_detailss", procedureName = "dm_dashboard_count_test_detailss", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_test_tested", procedureName = "dm_dashboard_count_test_tested", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_test_normals", procedureName = "dm_dashboard_count_test_normals", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_test_bothscrngchkup", procedureName = "dm_dashboard_count_test_bothscrngchkup", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_test_highrisk", procedureName = "dm_dashboard_count_test_highrisk", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_test_todayregd", procedureName = "dm_dashboard_count_test_todayregd", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_screening", procedureName = "dm_dashboard_count_screening", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_count_checkup", procedureName = "dm_dashboard_count_checkup", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "district", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "currentdatedate", type = String.class) }),

		// patient test download
		@NamedStoredProcedureQuery(name = "user_patient_test_details_download_dashboard", procedureName = "user_patient_test_details_download_dashboard", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testdate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "get_news_media_details_api", procedureName = "get_news_media_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "lab_count_box_aggrid_details", procedureName = "lab_count_box_aggrid_details", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "reception_count_box_aggrid_details", procedureName = "reception_count_box_aggrid_details", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_wrong_credentialdetail_details_id", procedureName = "patient_wrong_credentialdetail_details_id", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_ip", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_browserName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_wrong", type = String.class), }),

		@NamedStoredProcedureQuery(name = "patient_login_details_id", procedureName = "patient_login_details_id", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_ip", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_browserName", type = String.class), }),
		@NamedStoredProcedureQuery(name = "country_dashboard_view_count", procedureName = "country_dashboard_view_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// Total Pharmacy
		@NamedStoredProcedureQuery(name = "mys_dashboard_medical_emergencies", procedureName = "mys_dashboard_medical_emergencies", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "mys_dashboard_total_accidental_case", procedureName = "mys_dashboard_total_accidental_case", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// Diagnostic Lab
		@NamedStoredProcedureQuery(name = "mys_dashboard_total_ambulance_called", procedureName = "mys_dashboard_total_ambulance_called", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "mys_dashboard_organ_donated", procedureName = "mys_dashboard_organ_donated", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "mys_dashboard_total_life_saved", procedureName = "mys_dashboard_total_life_saved", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// Pathology Lab
		@NamedStoredProcedureQuery(name = "mys_dashboard_total_blood_donated", procedureName = "mys_dashboard_total_blood_donated", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "mys_dashboard_total_deliveries", procedureName = "mys_dashboard_total_deliveries", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "mys_dashboard_total_admission", procedureName = "mys_dashboard_total_admission", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "mys_dashboard_avg_waiting_time_division", procedureName = "mys_dashboard_avg_waiting_time_division", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "mys_dashboard_patient_by_division", procedureName = "mys_dashboard_patient_by_division", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "mys_dashboard_patient_by_gender", procedureName = "mys_dashboard_patient_by_gender", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "mys_dashboard_patient_by_hospital", procedureName = "mys_dashboard_patient_by_hospital", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),
		@NamedStoredProcedureQuery(name = "get_user_some_details_api", procedureName = "get_user_some_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "lab_package_add", procedureName = "lab_package_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getTestName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getPackagePrice", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getTestDiscount", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getLabId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "view_medicine_reminder_list_api", procedureName = "view_medicine_reminder_list_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pdate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_pet_list", procedureName = "get_pet_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "post_update_username", procedureName = "post_update_username", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "uhid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "username", type = String.class) }),

		@NamedStoredProcedureQuery(name = "username_is_exist", procedureName = "username_is_exist", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "uhid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "username", type = String.class) }),

		@NamedStoredProcedureQuery(name = "admin_calender_add", procedureName = "admin_calender_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getCountry", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getState", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getDist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getCity", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getChangeDay", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getDocName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getFileupload", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getUserId", type = String.class), }),

		@NamedStoredProcedureQuery(name = "update_medicine_reminder_id_api", procedureName = "update_medicine_reminder_id_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "medicineReminderId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "delete_news_media_api", procedureName = "delete_news_media_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dashboard_health_username", procedureName = "dashboard_health_username", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dashboardID", type = String.class), }),

		@NamedStoredProcedureQuery(name = "get_medicine_reminder_list_api", procedureName = "get_medicine_reminder_list_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "before15Min", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "after15Min", type = String.class) }),
		@NamedStoredProcedureQuery(name = "save_nasan_test_report_data", procedureName = "save_nasan_test_report_data", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "screeningDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testResult", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testUnit", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "refRange", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "sampleNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "jsondata", type = String.class) }),

		@NamedStoredProcedureQuery(name = "doctor_profile_modify_main", procedureName = "doctor_profile_modify_main", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_doctorId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_education", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_proimg", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dobid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fee", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_experience", type = String.class) }),
		@NamedStoredProcedureQuery(name = "doctor_profile_modify", procedureName = "doctor_profile_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_doctorId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_education", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_proimg", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dobid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_experience", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_get_lab", procedureName = "patient_get_lab", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_place", type = String.class), }),

		@NamedStoredProcedureQuery(name = "patient_packagelist_view", procedureName = "patient_packagelist_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = Integer.class) }),

		@NamedStoredProcedureQuery(name = "user_add_registration_new", procedureName = "user_add_registration_new", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_profileImg", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientId", type = BigInteger.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_gender", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_countryName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_stateName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dist", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_city", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_qrCode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "interesList", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "catagoryList", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abha_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhaarNoAbha", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dob", type = String.class) }),

		// added user_add_registration_new11 by keshav

		@NamedStoredProcedureQuery(name = "user_add_registration_new11", procedureName = "user_add_registration_new11", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_profileImg", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientId", type = BigInteger.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_gender", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_countryName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_stateName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dist", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_city", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_qrCode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "interesList", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "catagoryList", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abha_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhaarNoAbha", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dob", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_orderid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_paymentid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_bankDtls", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_bankTransId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_paymentMethod", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_paymentStatus", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_paymentDesc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_paymentDtls", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_salespackage", type = String.class), }),

		@NamedStoredProcedureQuery(name = "lab_add_walkinUser_registration11", procedureName = "lab_add_walkinUser_registration11", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_profileImg", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientId", type = BigInteger.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_gender", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_countryName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_stateName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dist", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_city", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_createdBy", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_qrCode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abha_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhaarNoAbha", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_orderid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_paymentid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_bankDtls", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_bankTransId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_paymentMethod", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_paymentStatus", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_paymentDesc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_paymentDtls", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_salespackage", type = String.class),

		}),

		@NamedStoredProcedureQuery(name = "view_user_interest_catagorylist", procedureName = "view_user_interest_catagorylist", parameters = {}),

		// Add Macfos by manmayee
		@NamedStoredProcedureQuery(name = "macfos_add", procedureName = "macfos_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_schemename", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_schemetype", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fromdate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_todate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_price", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_discountprice", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_couponcode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_status", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_address", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dist", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pin", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_location", type = String.class),

		}),
		// macfos view by manmayee

		@NamedStoredProcedureQuery(name = "macfos_user_organization", procedureName = "macfos_user_organization", parameters = {}),

		// macfos edit by manmayee
		@NamedStoredProcedureQuery(name = "macfos_organization_edit", procedureName = "macfos_organization_edit", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_ords", type = String.class) }),

		// modify Macfos by manmayee
		@NamedStoredProcedureQuery(name = "macfos_modify", procedureName = "macfos_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_schemeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_schemename", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_schemetype", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fromdate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_todate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_price", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_discountprice", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_couponcode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_status", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_address", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dist", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pin", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_location", type = String.class) }),

		@NamedStoredProcedureQuery(name = "post_medicine_reminder_api", procedureName = "post_medicine_reminder_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "medreminderdetails", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "medicinereminderother", type = String.class) }),

		@NamedStoredProcedureQuery(name = "post_activity_log_api", procedureName = "post_activity_log_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "activitylogdetails", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "puserid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pdeviceid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pdevicetoken", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pstatus", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "ptype", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pimeino", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_get_lab_list_api", procedureName = "patient_get_lab_list_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_place", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_version", procedureName = "get_version", parameters = {}),

		@NamedStoredProcedureQuery(name = "get_patient_details_throughid_api", procedureName = "get_patient_details_throughid_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "post_news_media_data_api", procedureName = "post_news_media_data_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dataUploaddetails", type = String.class) }),
		@NamedStoredProcedureQuery(name = "post_news_media_data_web", procedureName = "post_news_media_data_web", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dataUploaddetails", type = String.class) }),
		@NamedStoredProcedureQuery(name = "view_patient_order_list", procedureName = "view_patient_order_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "post_user_health_record_api", procedureName = "post_user_health_record_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "recorddate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "recordtime", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testresult", type = String.class) }),
		@NamedStoredProcedureQuery(name = "get_patient_medicalupload_details_bylimit", procedureName = "get_patient_medicalupload_details_bylimit", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "view_govt_scheme_content", procedureName = "view_govt_scheme_content", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "id", type = String.class) }),
		// allergy modify
		/*
		 * 04-01-2022
		 */
		@NamedStoredProcedureQuery(name = "get_syndicate_organization_api", procedureName = "get_syndicate_organization_api", parameters = {}),
		@NamedStoredProcedureQuery(name = "patient_prescription_testlist_details", procedureName = "patient_prescription_testlist_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dr_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "prescr_date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type = String.class) }),
		@NamedStoredProcedureQuery(name = "post_medicine_reminder_details_api", procedureName = "post_medicine_reminder_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "medid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "med_date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "med_time", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_patient_details_alergy_modify", procedureName = "user_patient_details_alergy_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_alernm", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_alertype", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_alerseverty", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_alerrect", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_alerupdatedby", type = String.class) }),
		@NamedStoredProcedureQuery(name = "lab_test_add", procedureName = "lab_test_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_group_list", procedureName = "user_group_list", parameters = {}),
		@NamedStoredProcedureQuery(name = "user_testname_list", procedureName = "user_testname_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "packagelist", type = String.class) }),

		@NamedStoredProcedureQuery(name = "lab_packagelist_view", procedureName = "lab_packagelist_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "view_chemist_medicine_list", procedureName = "view_chemist_medicine_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "id", type = String.class) }),
		@NamedStoredProcedureQuery(name = "view_medicine_stockdata", procedureName = "view_medicine_stockdata", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "uid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "save_medicine_details", procedureName = "save_medicine_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stripprice", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "disc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "batchno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "manfacdt", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "expdt", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "manfacno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stripqua", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "medstock", type = String.class) }),

		@NamedStoredProcedureQuery(name = "view_chemist_medicinelist_autosearch", procedureName = "view_chemist_medicinelist_autosearch", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "searchValue", type = String.class) }),

		@NamedStoredProcedureQuery(name = "save_allergies_api_data", procedureName = "save_allergies_api_data", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "allid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "allnameid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "alltypeid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "severity", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "reaction", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "updatedby", type = String.class) }),

		@NamedStoredProcedureQuery(name = "view_govt_scheme_list_api", procedureName = "view_govt_scheme_list_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class) }),
		/*
		 * View current doctor Details(Medication)
		 */
		@NamedStoredProcedureQuery(name = "current_doctor_list_details", procedureName = "current_doctor_list_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_medicine_details", procedureName = "patient_medicine_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = String.class),
		/*
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "dr_id", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "prescr_date", type
		 * = String.class)
		 */}),
		@NamedStoredProcedureQuery(name = "get_role_api", procedureName = "get_role_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class) }),
		@NamedStoredProcedureQuery(name = "get_login_details_multiple_user", procedureName = "get_login_details_multiple_user", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_username", type = String.class) }),
		/*
		 * View prescription
		 */
		@NamedStoredProcedureQuery(name = "patient_prescription_drlist_details", procedureName = "patient_prescription_drlist_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = BigInteger.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dr_ids", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "prescr_date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type = String.class), }),

		@NamedStoredProcedureQuery(name = "patient_prescription_medcnlist_details", procedureName = "patient_prescription_medcnlist_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = BigInteger.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dr_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "prescr_date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type = String.class) }),

		/** 28-12-2021 **/
		@NamedStoredProcedureQuery(name = "post_add_organization_api", procedureName = "post_add_organization_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "uniqueid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "orgname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "licno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "address", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "city", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pincode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "gst", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "healthprovider", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "docnameone", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fileone", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "docnametwo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "filetwo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "docnamethree", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "filethree", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "docnamefour", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "filefour", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_password", procedureName = "get_password", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mobile", type = String.class) }),

		@NamedStoredProcedureQuery(name = "post_doctor_rating_api", procedureName = "post_doctor_rating_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "drid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "rating", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "reviews", type = String.class) }),
		/* 23-12-2021 */
		@NamedStoredProcedureQuery(name = "view_medicine_details_for_delivery_process", procedureName = "view_medicine_details_for_delivery_process", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "organizationid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "medicineid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appointmentid", type = String.class) }),

		/** 21-12-2021 **/
		@NamedStoredProcedureQuery(name = "delete_from_list_api", procedureName = "delete_from_list_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		/* 20-12-2021 */
		@NamedStoredProcedureQuery(name = "post_family_doctor_api", procedureName = "post_family_doctor_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "name", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "speciality", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "eid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "apifor", type = String.class) }),
		@NamedStoredProcedureQuery(name = "get_ehealth_user_api", procedureName = "get_ehealth_user_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "searchval", type = String.class) }),
		@NamedStoredProcedureQuery(name = "post_family_details_api", procedureName = "post_family_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "memid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "relation", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "eid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "age", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "apifor", type = String.class) }),

		/* 16-12-2021 */
		@NamedStoredProcedureQuery(name = "post_other_profileimage_api", procedureName = "post_other_profileimage_api", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "docid", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "primg", type = String.class) }),

		@NamedStoredProcedureQuery(name = "update_doctor_profile_api", procedureName = "update_doctor_profile_api", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "drid", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "ddob", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bloodgrp", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dgender", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "education", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "expr", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "imano", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "panno", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "voteno", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "passportno", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "licence", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "licenceauthority", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "adhaarno", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dcountry", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dstate", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "ddist", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dcity", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "daddress", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pincode", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mob", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "email", type = String.class) }),

		@NamedStoredProcedureQuery(name = "updateUserProfile", procedureName = "update_user_profile_api", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regid", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patdob", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bloodgroup", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "address", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "maritialstatus", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "occupation", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "qualification", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "specialization", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pancard", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "passport", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "adharcard", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "votercard", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "licence", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "licenceauth", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "email", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pin", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "city", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dist", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mobile", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fname", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "lname", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "gender", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_user_emergency_list_api", procedureName = "get_user_emergency_list_api", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_user_family_doctor_list_api", procedureName = "get_user_family_doctor_list_api", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		/* 15-12-2021 */
		@NamedStoredProcedureQuery(name = "post_doctor_digitalsignature_api", procedureName = "post_doctor_digitalsignature_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "docid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dsign", type = String.class) }),

		/** 09-12-2021 (Modified) **/
		@NamedStoredProcedureQuery(name = "update_user_phc_api", procedureName = "update_user_phc_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "phc", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_phc_list_api", procedureName = "get_phc_list_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_patient_medicalupload_details", procedureName = "get_patient_medicalupload_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pageno", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "typeidno", type = Integer.class) }),

		/* 10-12-2021 */
		@NamedStoredProcedureQuery(name = "view_organDonor_details", procedureName = "view_organDonor_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_organ_donation_details_pdf", procedureName = "user_organ_donation_details_pdf", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "user_organ_wittnessList", procedureName = "user_organ_wittnessList", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "view_organDonor_witness", procedureName = "view_organdonor_witness", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "organ_list_id", procedureName = "organ_list_id", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "tissue_list_id", procedureName = "tissue_list_id", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		/** 08-12-2021 **/
		@NamedStoredProcedureQuery(name = "get_referred_user_list_api", procedureName = "get_referred_user_list_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "user_doctor_list_by_org", procedureName = "user_doctor_list_by_org", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		/** 06-12-2021 **/
		@NamedStoredProcedureQuery(name = "view_receptionist_appointment_list", procedureName = "view_receptionist_appointment_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class) }),

		/** 04-12-2021 **/
		@NamedStoredProcedureQuery(name = "get_lt_phc_location", procedureName = "get_lt_phc_location", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "get_user_current_medicine_list_api", procedureName = "get_user_current_medicine_list_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		/** 30-11-2021 **/
		@NamedStoredProcedureQuery(name = "get_confirmed_patient_list", procedureName = "get_confirmed_patient_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "drid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_doctor_receptionist_list", procedureName = "get_doctor_receptionist_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "drid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "roleid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_ambulance_monthlyoverview_api", procedureName = "get_ambulance_monthlyoverview_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "ambid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromdate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "todate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_ambulancemonthlyoverview_bystatus_list", procedureName = "get_ambulancemonthlyoverview_bystatus_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "ambid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "apptstatus", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "frmdt", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "todt", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_bldbnk_monthlyoverview_api", procedureName = "get_bldbnk_monthlyoverview_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bldbnkid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromdate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "todate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_bldbnkmonthlyoverview_bystatus_list", procedureName = "get_bldbnkmonthlyoverview_bystatus_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bldbnkid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "apptstatus", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "frmdt", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "todt", type = String.class) }),

		@NamedStoredProcedureQuery(name = "post_share_appointment_api", procedureName = "post_share_appointment_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "drid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "refdrid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "notes", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_pharmacy_monthlyoverview_api", procedureName = "get_pharmacy_monthlyoverview_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pharmacyid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromdate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "todate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_pharmacymonthlyoverview_bystatus_list", procedureName = "get_pharmacymonthlyoverview_bystatus_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pharmacyid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "apptstatus", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "frmdt", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "todt", type = String.class) }),

		/* 29-11-2021 */
		@NamedStoredProcedureQuery(name = "get_doctor_monthlyoverview_api", procedureName = "get_doctor_monthlyoverview_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "drid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromdate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "todate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_doctormonthlyoverview_bystatus_list", procedureName = "get_doctormonthlyoverview_bystatus_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "drid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "apptstatus", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "frmdt", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "todt", type = String.class) }),

		@NamedStoredProcedureQuery(name = "view_user_organ_donation", procedureName = "view_user_organ_donation", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "view_user_donated_organ_list", procedureName = "view_user_donated_organ_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		/* 25-11-2021 */

		@NamedStoredProcedureQuery(name = "get_patient_family_details_api", procedureName = "get_patient_family_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "pharmacy_list_by_searchvalue", procedureName = "pharmacy_list_by_searchvalue", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "search", type = String.class) }),
		@NamedStoredProcedureQuery(name = "pathology_lab_list_by_searchvalue", procedureName = "pathology_lab_list_by_searchvalue", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "search", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_patient_medicalcondition_history_api", procedureName = "get_patient_medicalcondition_history_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		/* 24-11-2021 */
		@NamedStoredProcedureQuery(name = "get_patient_majorillness_history_api", procedureName = "get_patient_majorillness_history_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_patient_majorsurgery_history_api", procedureName = "get_patient_majorsurgery_history_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "saveOtherSystemAPIDataUKD", procedureName = "ukd_save_other_system_api_data", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "screeningDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testResult", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testUnit", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "refRange", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "sampleNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "jsondata", type = String.class) }),

		/** 22-11-2021 **/
		@NamedStoredProcedureQuery(name = "get_disease_info_list_api", procedureName = "get_disease_info_list_api", parameters = {}),

		/** 18-11-2021 **/
		@NamedStoredProcedureQuery(name = "check_allergies_available_api", procedureName = "check_allergies_available_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "allnameid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "alltypeid", type = String.class) }),

		/* 16-11-2021 */
		@NamedStoredProcedureQuery(name = "get_document_typelist_api", procedureName = "get_document_typelist_api", parameters = {}),
		@NamedStoredProcedureQuery(name = "post_medical_dataupload_api", procedureName = "post_medical_dataupload_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dataUploaddetails", type = String.class) }),

		/** 11-11-2021 **/
		@NamedStoredProcedureQuery(name = "get_patient_smoking_dropdown", procedureName = "get_patient_smoking_dropdown", parameters = {}),
		@NamedStoredProcedureQuery(name = "get_patient_alcohol_list_api", procedureName = "get_patient_alcohol_list_api", parameters = {}),

		@NamedStoredProcedureQuery(name = "post_insurance_details_api", procedureName = "post_insurance_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "insuranceDetails", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "ins_uniqueid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fileone", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "filetwo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "filethree", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "filefour", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "docnameone", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "docnametwo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "docnamethree", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "docnamefour", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_patient_insurance_list_api", procedureName = "get_patient_insurance_list_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "get_patient_insurance_details_api", procedureName = "get_patient_insurance_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "key", type = String.class) }),
		@NamedStoredProcedureQuery(name = "post_lifestyle_details_api", procedureName = "post_lifestyle_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "lifestylehistory", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "uid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "get_patient_lifestyle_details_api", procedureName = "get_patient_lifestyle_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_immunization_type_api", procedureName = "get_immunization_type_api", parameters = {}),

		@NamedStoredProcedureQuery(name = "post_immunization_details_api", procedureName = "post_immunization_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "immunizationdetails", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_patient_immunization_details_api", procedureName = "get_patient_immunization_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "update_patient_immunization_status_api", procedureName = "update_patient_immunization_status_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "imslno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "imstatus", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_doctor_my_patient_list", procedureName = "get_doctor_my_patient_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "drid", type = String.class) }),

		/* 10-11-2021 */
		@NamedStoredProcedureQuery(name = "viewMedTeltestList", procedureName = "view_medtellist_apidata", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "start", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "search", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_bloodbank_org_list_api", procedureName = "get_bloodbank_org_list_api", parameters = {}),
		@NamedStoredProcedureQuery(name = "post_bloodbank_details_api", procedureName = "post_bloodbank_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bloodBankDetails", type = String.class) }),
		@NamedStoredProcedureQuery(name = "get_patient_bloodbank_details_api", procedureName = "get_patient_bloodbank_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "view_patient_bloodbank_request_list", procedureName = "view_patient_bloodbank_request_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "uid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pstatus", type = String.class) }),
		@NamedStoredProcedureQuery(name = "change_bloodbank_status", procedureName = "change_bloodbank_status", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "orderid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class) }),

		/* 09-11-2021 */
		@NamedStoredProcedureQuery(name = "post_ambulance_details_api", procedureName = "post_ambulance_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "ambulancedetails", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_patient_ambulance_details", procedureName = "get_patient_ambulance_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "view_patient_ambulance_request_list", procedureName = "view_patient_ambulance_request_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "uid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pstatus", type = String.class) }),

		@NamedStoredProcedureQuery(name = "change_ambulance_status", procedureName = "change_ambulance_status", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "orderid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_ambulance_org_list_api", procedureName = "get_ambulance_org_list_api", parameters = {}),

		/* 08-11-2021 */
		@NamedStoredProcedureQuery(name = "get_drid_mobile_emergency", procedureName = "get_drid_mobile_emergency", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "drid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "uhid_number_exist", procedureName = "uhid_number_exist", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "uhid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "check_emailmobile_exist", procedureName = "check_emailmobile_exist", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "view_user_priscription_details", procedureName = "view_user_priscription_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "view_user_test_details", procedureName = "view_user_test_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "userViewTestList", procedureName = "user_view_testlist_apidata", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "start", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "search", type = String.class) }),
		@NamedStoredProcedureQuery(name = "post_organ_details_api", procedureName = "post_organ_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "donordetails", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "organlist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "witnesslist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patient_id", type = String.class) }),

		@NamedStoredProcedureQuery(name = "post_organ_details", procedureName = "post_organ_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "donordetails", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "organlist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "witnesslist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patient_id", type = String.class) }),

		@NamedStoredProcedureQuery(name = "check_userid_exist", procedureName = "check_userid_exist", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "change_password", procedureName = "change_password", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type = String.class) }),

		// procedures for mobile api
		@NamedStoredProcedureQuery(name = "test_name_list", procedureName = "test_name_list", parameters = {}),
		/* 101 */
		@NamedStoredProcedureQuery(name = "organ_list", procedureName = "organ_list", parameters = {}),
		/* 102 */
		@NamedStoredProcedureQuery(name = "tissue_list", procedureName = "tissue_list", parameters = {}),
		/** 12-10-2021 **/
		@NamedStoredProcedureQuery(name = "change_test_status", procedureName = "change_test_status", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "orderid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class) }),
		@NamedStoredProcedureQuery(name = "view_test_orderlist_bylab", procedureName = "view_test_orderlist_bylab", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "view_requested_test_details", procedureName = "view_requested_test_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "orderid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "post_lab_request_byuser", procedureName = "post_lab_request_byuser", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testsubquery", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "lab_list_by_location", procedureName = "lab_list_by_location", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "location", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "city", type = String.class) }),
		@NamedStoredProcedureQuery(name = "view_teststatus_orderlist", procedureName = "view_teststatus_orderlist", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class) }),

		/* 06-10-2021 - GEO MITRAA */
		@NamedStoredProcedureQuery(name = "save_patient_registration_by_geo", procedureName = "save_patient_registration_by_geo", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "firstname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "lastname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "statename", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "cityid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "address", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pincode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bloodgroup", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "occp", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "age", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "maritialstatus", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pancard", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "votercard", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhaar", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "licenceno", type = String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "height", type =
				// String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "weight", type =
				// String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "bmi", type =
				// String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "pulse", type =
				// String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "respiration", type
				// = String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "systolicbp", type
				// = String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "diastolicbp", type
				// = String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "oxygensaturation",
				// type = String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "tempincel", type =
				// String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "insertvitalquery", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "qualification", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "specialization", type = String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "emername", type =
				// String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "emercontact", type
				// = String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "relation", type =
				// String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "insertemercontactquery", type = String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "familydoctorname",
				// type = String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name =
				// "familydoctorcontactno", type = String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "speciality", type
				// = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "insertfamilydocquery", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "gender", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "hospital", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "qrcode", type = String.class) }),

		@NamedStoredProcedureQuery(name = "geo_post_doctor_medication", procedureName = "geo_post_doctor_medication", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "medname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "noofdose", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "duration", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "remarks", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctor", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "datamorn", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "datanoon", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dataeven", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "quantity", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorname", type = String.class) }),

		@NamedStoredProcedureQuery(name = "geo_post_doctor_test_details", procedureName = "geo_post_doctor_test_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctor", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "remarks", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testgroup", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorname", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_dashboard_timeline", procedureName = "patient_dashboard_timeline", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),
		// Health Provider
		@NamedStoredProcedureQuery(name = "user_get_doctor_list", procedureName = "user_get_doctor_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "user_get_doctor_sublistlist", procedureName = "user_get_doctor_sublistlist", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "id", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_full_address", procedureName = "get_full_address", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "provider_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctype", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "place", type = String.class) }),

		@NamedStoredProcedureQuery(name = "post_doctor_test_details", procedureName = "post_doctor_test_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctor", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "remarks", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testgroup", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testname", type = String.class) }),
		/* 05-10-2021 - GEO MITRAA */
		@NamedStoredProcedureQuery(name = "geo_post_doctor_appointment", procedureName = "geo_post_doctor_appointment", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_datefrom", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_caspaper", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_opdid", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_timefrom", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_doctor", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_notes", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_appid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_hospitalname", type = String.class), }),

		@NamedStoredProcedureQuery(name = "view_user_testdtls_byappno", procedureName = "view_user_testdtls_byappno", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type = String.class) }),

		@NamedStoredProcedureQuery(name = "geo_update_appointment_status", procedureName = "geo_update_appointment_status", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appstatus", type = String.class) }),

		@NamedStoredProcedureQuery(name = "geo_post_pharmacy_request_byuser", procedureName = "geo_post_pharmacy_request_byuser", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "orderid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pharmid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "medname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pnote", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		/* 02-10-2021 - GEO MITRAA */
		/* 82 */
		/*
		 * @NamedStoredProcedureQuery(name = "save_patient_registration_by_geo",
		 * procedureName = "save_patient_registration_by_geo", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "firstname", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "lastname", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "countryid", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "countryname", type
		 * = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "stateid", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "statename", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "districtid", type
		 * = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "cityid", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "address", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "pincode", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "mobile", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "mail", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "bloodgroup", type
		 * = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "occp", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "age", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "dob", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "maritialstatus",
		 * type = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "pancard", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "votercard", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhaar", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "licenceno", type =
		 * String.class), // @StoredProcedureParameter(mode = ParameterMode.IN, name =
		 * "height", type = // String.class), // @StoredProcedureParameter(mode =
		 * ParameterMode.IN, name = "weight", type = // String.class),
		 * // @StoredProcedureParameter(mode = ParameterMode.IN, name = "bmi", type = //
		 * String.class), // @StoredProcedureParameter(mode = ParameterMode.IN, name =
		 * "pulse", type = // String.class), // @StoredProcedureParameter(mode =
		 * ParameterMode.IN, name = "respiration", type // = String.class),
		 * // @StoredProcedureParameter(mode = ParameterMode.IN, name = "systolicbp",
		 * type // = String.class), // @StoredProcedureParameter(mode =
		 * ParameterMode.IN, name = "diastolicbp", type // = String.class),
		 * // @StoredProcedureParameter(mode = ParameterMode.IN, name =
		 * "oxygensaturation", // type = String.class),
		 * // @StoredProcedureParameter(mode = ParameterMode.IN, name = "tempincel",
		 * type = // String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "insertvitalquery",
		 * type = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "qualification",
		 * type = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "specialization",
		 * type = String.class), // @StoredProcedureParameter(mode = ParameterMode.IN,
		 * name = "emername", type = // String.class), // @StoredProcedureParameter(mode
		 * = ParameterMode.IN, name = "emercontact", type // = String.class),
		 * // @StoredProcedureParameter(mode = ParameterMode.IN, name = "relation", type
		 * = // String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name =
		 * "insertemercontactquery", type = String.class),
		 * // @StoredProcedureParameter(mode = ParameterMode.IN, name =
		 * "familydoctorname", // type = String.class),
		 * // @StoredProcedureParameter(mode = ParameterMode.IN, name = //
		 * "familydoctorcontactno", type = String.class),
		 * // @StoredProcedureParameter(mode = ParameterMode.IN, name = "speciality",
		 * type // = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name =
		 * "insertfamilydocquery", type = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "gender", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "hospital", type =
		 * String.class) }),
		 */

		// * * for login routines

		/* Mobile Sign Up & Log In */
		@NamedStoredProcedureQuery(name = "getCountryList", procedureName = "user_country_list", parameters = {}),
		@NamedStoredProcedureQuery(name = "getUserTitleList", procedureName = "user_title_list", parameters = {}),
		@NamedStoredProcedureQuery(name = "getGenderList", procedureName = "user_gender_list", parameters = {}),
		// @NamedStoredProcedureQuery(name = "getStateList", procedureName =
		// "user_state_list", parameters = {
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type =
		// Integer.class) }),
		@NamedStoredProcedureQuery(name = "searchByPatientId", procedureName = "search_by_patient_id", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regNo", type = String.class) }),
		/* 6 */
		@NamedStoredProcedureQuery(name = "screeningTestAppointment", procedureName = "appointment_for_screeningtest", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testTime", type = String.class) }),
		/* 7 */
		@NamedStoredProcedureQuery(name = "screeningChkUpAppointment", procedureName = "appointment_for_screeningchkup", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testTime", type = String.class) }),
		/* 8 */
		// @NamedStoredProcedureQuery(name = "registerPatientByPathologist",
		// procedureName = "user_registration_mobile", parameters = {
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "regId", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "patName", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "patMobile", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "profileImage",
		// type = String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "patAge", type =
		// Integer.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "patGender", type =
		// Integer.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type =
		// Integer.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type =
		// Integer.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "height", type =
		// Double.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "weight", type =
		// Double.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "patEmail", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhar", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "enteredBy", type =
		// String.class) }),

		// Monthly overview
		@NamedStoredProcedureQuery(name = "ambulance_dashboardpiechart_count", procedureName = "ambulance_dashboardpiechart_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "bloodbank_dashboardpiechart_count", procedureName = "bloodbank_dashboardpiechart_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "chemist_dashboardpiechart_count", procedureName = "chemist_dashboardpiechart_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "lab_dashboardpiechart_count", procedureName = "lab_dashboardpiechart_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "reception_dashboardpiechart_count", procedureName = "reception_dashboardpiechart_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "registerPatientByPathologist", procedureName = "user_registration_mobile", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patMobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "profileImage", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patAge", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patGender", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "height", type = Double.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "weight", type = Double.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patEmail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhar", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "enteredBy", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "city", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "qrcode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "platform", type = String.class), }),
		/* 9 */
		@NamedStoredProcedureQuery(name = "saveMedTelApiData", procedureName = "save_medtel_api_data", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "medTelId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "thpId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "thpName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pMobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pGender", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pAge", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "screeningDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "reportUrl", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testGroup", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testResult", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "jsondata", type = String.class) }),
		/* 10 */
		@NamedStoredProcedureQuery(name = "appointmentScreenTestListData", procedureName = "get_appointmentlist_apiscrntestdata", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appointDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "labid", type = String.class) }),
		/* 11 */
		@NamedStoredProcedureQuery(name = "appointmentScreenChkUpListData", procedureName = "get_appointmentlist_apiscrnchkupdata", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appointDate", type = String.class) }),
		/* 12 */
		@NamedStoredProcedureQuery(name = "changeScreeningTestStatus", procedureName = "change_screeningtest_status_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "screenTestId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "screenTestStatus", type = String.class) }),
		/* 13 */
		@NamedStoredProcedureQuery(name = "changeCheckUpStatus", procedureName = "change_checkup_status_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "screenTestId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "screenTestStatus", type = String.class) }),
		/* 14 */
		// @NamedStoredProcedureQuery(name = "viewMedTeltestList", procedureName =
		// "view_medtellist_apidata", parameters = {}),
		/*
		 * @NamedStoredProcedureQuery(name = "viewMedTeltestList", procedureName =
		 * "view_medtellist_apidata", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "start", type =
		 * Integer.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "search", type =
		 * String.class) }),
		 */
		@NamedStoredProcedureQuery(name = "view_medicine_orderlist_bypharmacist", procedureName = "view_medicine_orderlist_bypharmacist", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "change_medicine_status", procedureName = "change_medicine_status", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "orderid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class) }),

		@NamedStoredProcedureQuery(name = "ambulance_list", procedureName = "ambulance_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "bloodbank_list", procedureName = "bloodbank_list", parameters = {}),

		/*
		 * Patient Ambulance Request Deepak
		 */
		@NamedStoredProcedureQuery(name = "patient_autoserach_bloodbank_owner", procedureName = "patient_autoserach_bloodbank_owner", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "searchValue", type = String.class) }),
		/*
		 * Patient Blood Bank Request Deepak
		 */

		@NamedStoredProcedureQuery(name = "patient_bloodBank_request_save", procedureName = "patient_bloodBank_request_save", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "values", type = String.class), }),
		/*
		 * Patient Blood Bank view Deepak
		 */

		@NamedStoredProcedureQuery(name = "patient_bloodBank_request_view", procedureName = "patient_bloodBank_request_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),
		/*
		 * view Patient blood bank lists Request
		 */
		@NamedStoredProcedureQuery(name = "blood_bank_patient_lists", procedureName = "blood_bank_patient_lists", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_date", type = String.class) }),
		/*
		 * view Patient blood bank status
		 */
		@NamedStoredProcedureQuery(name = "save_blood_bank_status", procedureName = "save_blood_bank_status", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_order", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_status", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bloodbankNote", type = String.class) }),
		/*** blood bank dash board count funtion **/
		@NamedStoredProcedureQuery(name = "bloodbank_dashboard_count", procedureName = "bloodbank_dashboard_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "ngo_list", procedureName = "ngo_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "viewMedTeltestListId", procedureName = "view_medtellist_apidata", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regno", type = String.class) }),

		/* 15 */
		@NamedStoredProcedureQuery(name = "viewMedTeltestDetails", procedureName = "view_medteldetails_apidata", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "medteluniqueid", type = String.class) }),
		/* 16 */
		@NamedStoredProcedureQuery(name = "getPatientRegistrationList", procedureName = "get_registered_patient_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "saveOtherSystemAPIData", procedureName = "save_other_system_api_data", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pMobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "screeningDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testResult", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testUnit", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "refRange", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "sampleNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "jsondata", type = String.class) }),

		/**
		 * for Dashboard Api--------By Amar
		 */
		@NamedStoredProcedureQuery(name = "dashboard_get_test_report_api", procedureName = "dashboard_get_test_report_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "name", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dashboard_patient_test_names_api", procedureName = "dashboard_patient_test_names_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "name", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dashboard_patient_test_results_api", procedureName = "dashboard_patient_test_results_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "groupname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "name", type = String.class) }),

		// For Dm disease

		@NamedStoredProcedureQuery(name = "dm_ashboard_total_cardiovascular_heart_disease", procedureName = "dm_ashboard_total_cardiovascular_heart_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_liver_disease", procedureName = "dm_dashboard_liver_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class) }),

		// For cm dashboard
		@NamedStoredProcedureQuery(name = "cm_dashboard_total_heart_thyroid_disease", procedureName = "cm_dashboard_total_heart_thyroid_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_heart_liver_disease", procedureName = "cm_dashboard_total_heart_liver_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_heart_kidney_disease", procedureName = "cm_dashboard_total_heart_kidney_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_heart_disease", procedureName = "cm_dashboard_total_heart_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_coronary_heart_disease", procedureName = "cm_dashboard_total_coronary_heart_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_cardiovascular_heart_disease", procedureName = "cm_dashboard_total_cardiovascular_heart_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// Cm dashboard drilldown

		@NamedStoredProcedureQuery(name = "cm_dashboard_areawise_patientno_drilldown", procedureName = "cm_dashboard_areawise_patientno_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_areawise_patientno_aggrid", procedureName = "cm_dashboard_areawise_patientno_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_hlthchkup_status_drilldown", procedureName = "cm_dashboard_total_hlthchkup_status_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "gender1", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_hlthchkup_diseasewise_drilldown", procedureName = "cm_dashboard_total_hlthchkup_diseasewise_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),
		@NamedStoredProcedureQuery(name = "cm_dashboard_total_hlthchkup_status_aggrid", procedureName = "cm_dashboard_total_hlthchkup_status_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_age_wise_healthchkup_drilldown", procedureName = "cm_dashboard_age_wise_healthchkup_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_highrisk_location_drilldown", procedureName = "cm_dashboard_highrisk_location_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),
		@NamedStoredProcedureQuery(name = "cm_dashboard_highrisk_location_aggrid", procedureName = "cm_dashboard_highrisk_location_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_highrisk_location_wise_drilldown", procedureName = "cm_dashboard_highrisk_location_wise_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_highriskdata_aggrid", procedureName = "cm_dashboard_highriskdata_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_testwise_health_checkup_drilldown", procedureName = "cm_dashboard_testwise_health_checkup_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_testwise_health_checkup_aggrid", procedureName = "cm_dashboard_testwise_health_checkup_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_top_trending_disease_drilldown", procedureName = "cm_dashboard_top_trending_disease_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_top_trending_disease_aggrid", procedureName = "cm_dashboard_top_trending_disease_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_bp_drilldown", procedureName = "cm_dashboard_total_bp_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_bp_aggrid", procedureName = "cm_dashboard_total_bp_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_bmi_drilldown", procedureName = "cm_dashboard_total_bmi_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_bmi_aggrid", procedureName = "cm_dashboard_total_bmi_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_cardiovascular_drilldown", procedureName = "cm_dashboard_total_cardiovascular_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_cardiovascular_aggrid", procedureName = "cm_dashboard_total_cardiovascular_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_coronary_drilldown", procedureName = "cm_dashboard_total_coronary_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_coronary_aggrid", procedureName = "cm_dashboard_total_coronary_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_heart_disease_drilldown", procedureName = "cm_dashboard_total_heart_disease_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_heart_disease_aggrid", procedureName = "cm_dashboard_total_heart_disease_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_kidney_drilldown", procedureName = "cm_dashboard_total_kidney_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_kidney_aggrid", procedureName = "cm_dashboard_total_kidney_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_liver_drilldown", procedureName = "cm_dashboard_total_liver_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_liver_aggrid", procedureName = "cm_dashboard_total_liver_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_thyroid_drilldown", procedureName = "cm_dashboard_total_thyroid_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_thyroid_aggrid", procedureName = "cm_dashboard_total_thyroid_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_genderwise_patient_drilldown", procedureName = "cm_dashboard_genderwise_patient_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_genderwise_patient_aggrid", procedureName = "cm_dashboard_genderwise_patient_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_disease_male_female_drilldown", procedureName = "cm_dashboard_disease_male_female_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "gender1", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_disease_male_female_aggrid", procedureName = "cm_dashboard_disease_male_female_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_sugar_drilldown", procedureName = "cm_dashboard_sugar_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_sugar_aggrid", procedureName = "cm_dashboard_sugar_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_myeloma_drilldown", procedureName = "cm_dashboard_myeloma_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_myeloma_aggrid", procedureName = "cm_dashboard_myeloma_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_agewise_status_aggrid", procedureName = "cm_dashboard_agewise_status_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		/*
		 * @NamedStoredProcedureQuery(name = "cm_dashboard_agewise_status_aggrid",
		 * procedureName = "cm_dashboard_agewise_status_aggrid", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type =
		 * String.class)}),
		 */

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_malnutrition_disease", procedureName = "cm_dashboard_total_malnutrition_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_dehydration_disease", procedureName = "cm_dashboard_total_dehydration_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_malnutrition_drilldown", procedureName = "cm_dashboard_malnutrition_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_malnutrition_aggrid", procedureName = "cm_dashboard_malnutrition_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_dehydration_drilldown", procedureName = "cm_dashboard_dehydration_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_dehydration_aggrid", procedureName = "cm_dashboard_dehydration_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),

		/*
		 * @NamedStoredProcedureQuery(name = "cm_dashboard_agewise_status_aggrid",
		 * procedureName = "cm_dashboard_agewise_status_aggrid", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type =
		 * String.class)}),
		 */

		/**
		 * for User registration--------By Amar
		 */
		@NamedStoredProcedureQuery(name = "user_title_list", procedureName = "user_title_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "user_country_list", procedureName = "user_country_list", parameters = {}),

		// @NamedStoredProcedureQuery(name = "user_speciality_list", procedureName =
		// "user_speciality_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "user_speciality_list", procedureName = "user_speciality_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "roleid", type = Integer.class) }),

		@NamedStoredProcedureQuery(name = "user_bloodGroup_list", procedureName = "user_bloodGroup_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "user_roleUser_list", procedureName = "user_roleUser_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "user_patient_profile_gender_drpdwn", procedureName = "user_patient_profile_gender_drpdwn", parameters = {}),

		@NamedStoredProcedureQuery(name = "user_state_list", procedureName = "user_state_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = Integer.class) }),

		@NamedStoredProcedureQuery(name = "user_district_list", procedureName = "user_district_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_city_list", procedureName = "user_city_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_autoSearch_organization_list", procedureName = "user_autoSearch_organization_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "searchValue", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "roleid", type = Integer.class) }),

		@NamedStoredProcedureQuery(name = "user_plan_card", procedureName = "user_plan_card", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "descName", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_add_registration", procedureName = "user_add_registration", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_profileImg", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientId", type = BigInteger.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_gender", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_countryName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_stateName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dist", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_city", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_qrCode", type = String.class), }),
		@NamedStoredProcedureQuery(name = "user_add_prof_registration", procedureName = "user_add_prof_registration", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_profileImg", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_hsId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_name", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_exp", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_role", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_speciality", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_jobType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_gender", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_address", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dist", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_city", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pin", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_file", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_patient_profile_maritialsts_drpdwn", procedureName = "user_patient_profile_maritialsts_drpdwn", parameters = {}),

		@NamedStoredProcedureQuery(name = "organisation_type_drpdwn", procedureName = "organisation_type_drpdwn", parameters = {}),

		@NamedStoredProcedureQuery(name = "user_add_organisation", procedureName = "user_add_organisation", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_uniqueid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_orgName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_orgAddress", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_orgTypeId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_orgRegdNo", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_orgGst", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getCountry", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getState", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getDist", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getCity", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getOrgPin", type = String.class), }),
		@NamedStoredProcedureQuery(name = "user_add_organisation_document", procedureName = "user_add_organisation_document", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_uniqueid", type = String.class), }),

		/*
		 * View patient Details(Lab)
		 */

		@NamedStoredProcedureQuery(name = "lab_uhidno_autosearch", procedureName = "lab_uhidno_autosearch", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "searchValue", type = String.class) }),

		@NamedStoredProcedureQuery(name = "view_health_screening", procedureName = "view_health_screening", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "lab_health_screening_add", procedureName = "lab_health_screening_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientIds", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getStartDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getStartTime", type = String.class), }),

		@NamedStoredProcedureQuery(name = "lab_dashboard_count", procedureName = "lab_dashboard_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "lab_dashboard_test_report_done", procedureName = "lab_dashboard_test_report_done", parameters = {}),

		@NamedStoredProcedureQuery(name = "lab_dashboard_health_checkup", procedureName = "lab_dashboard_health_checkup", parameters = {}),

		//
		// @NamedStoredProcedureQuery(name = "lab_dashboard_view", procedureName =
		// "lab_dashboard_view", parameters = {}),

		/**
		 * for Lab WalkinUser Registration --------By Amar
		 */

		@NamedStoredProcedureQuery(name = "lab_walkinUser_getAddress", procedureName = "lab_walkinUser_getAddress", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = String.class), }),

		/*
		 * @NamedStoredProcedureQuery(name = "lab_add_walkinUser_registration",
		 * procedureName = "lab_add_walkinUser_registration", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_profileImg",
		 * type = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientId", type
		 * = BigInteger.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type =
		 * Integer.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fName", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lName", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_gender", type =
		 * Integer.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_countryName",
		 * type = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type =
		 * Integer.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_stateName", type
		 * = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type =
		 * Integer.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dist", type =
		 * Integer.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_city", type =
		 * Integer.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mob", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mail", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userId", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_password", type
		 * = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_createdBy", type
		 * = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_qrCode", type =
		 * String.class) }),
		 */

		@NamedStoredProcedureQuery(name = "lab_add_walkinUser_registration", procedureName = "lab_add_walkinUser_registration", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_profileImg", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientId", type = BigInteger.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_gender", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_countryName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_stateName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dist", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_city", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_createdBy", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_qrCode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abha_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhaarNoAbha", type = String.class) }),
		/**
		 * for Lab Test Report --------By Amar
		 */

		@NamedStoredProcedureQuery(name = "user_patient_test_view_details", procedureName = "user_patient_test_view_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "labid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pageno", type = Integer.class), }),
		// Test Report Group Name
		@NamedStoredProcedureQuery(name = "user_test_report_groupname", procedureName = "user_test_report_groupname", parameters = {}),

		// Machine Type Group Name

		@NamedStoredProcedureQuery(name = "user_test_report_groupname_machinetype", procedureName = "user_test_report_groupname_machinetype", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "machineId", type = String.class) }),

		// Machine Type Lists
		@NamedStoredProcedureQuery(name = "user_machinetype_lists", procedureName = "user_machinetype_lists", parameters = {}),

		@NamedStoredProcedureQuery(name = "user_test_report_by_grpName", procedureName = "user_test_report_by_grpName", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "grpId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mType", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_test_report_add_report", procedureName = "user_test_report_add_report", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_testSubQuery", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class),

		}),
		@NamedStoredProcedureQuery(name = "lab_update_sms_status", procedureName = "lab_update_sms_status", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testdate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class) }),

		// get search patient
		@NamedStoredProcedureQuery(name = "user_patient_test_view_search_details", procedureName = "user_patient_test_view_search_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "labid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pageno", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_searchValue", type = String.class), }),

		/**
		 * for Health Chart --------By Amar
		 */
		@NamedStoredProcedureQuery(name = "patient_healthChart_forHematology", procedureName = "patient_healthChart_forHematology", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_healthChart_forKidneyTest", procedureName = "patient_healthChart_forKidneyTest", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_healthChart_forLipidProfile", procedureName = "patient_healthChart_forLipidProfile", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_healthChart_forBloodSugar", procedureName = "patient_healthChart_forBloodSugar", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_healthChart_forElectrolyte", procedureName = "patient_healthChart_forElectrolyte", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_healthChart_forLiverTest", procedureName = "patient_healthChart_forLiverTest", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_patient_health_chart_details", procedureName = "user_patient_health_chart_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_patient_health_chart", procedureName = "user_patient_health_chart", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),

		/**
		 * for document upload --------By Amar
		 */

		/*
		 * document upload
		 */
		/*
		 * document upload
		 */
		@NamedStoredProcedureQuery(name = "patient_medical_data_upload_add", procedureName = "patient_medical_data_upload_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_type", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_documentupload", type = String.class), }), /*
																														 * /*
																														 * >
																														 * >
																														 * >
																														 * >
																														 * >
																														 * >
																														 * >
																														 * 4b8f7da6707cc5e0791a102c2cdd38203db38d2d
																														 * view
																														 * documt
																														 * upload
																														 * 1
																														 */
		@NamedStoredProcedureQuery(name = "patient_medicaldata_upload_view", procedureName = "patient_medicaldata_upload_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		/*
		 * view/edit document upload
		 */
		@NamedStoredProcedureQuery(name = "patient_medicaldata_upload_view_details", procedureName = "patient_medicaldata_upload_view_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		/* Deepak */

		// // for Doctor dropdown in consultation module

		@NamedStoredProcedureQuery(name = "get-CountryList", procedureName = "user_country_list", parameters = {}),
		@NamedStoredProcedureQuery(name = "get_state_list", procedureName = "user_state_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = Integer.class) }),
		@NamedStoredProcedureQuery(name = "user_get_city_list", procedureName = "user_get_city_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateid", type = String.class) }),

		// // for Doctor dropdown in consultation module
		@NamedStoredProcedureQuery(name = "user_doctor_list", procedureName = "user_doctor_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "specialistId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "cityId", type = String.class) }),
		// // for Doctor dropdown in consultation module
		// @NamedStoredProcedureQuery(name = "user_hospital_list", procedureName =
		// "user_hospital_list", parameters = {
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorName", type
		// = String.class) }),

		// // get doctor avaible
		// @NamedStoredProcedureQuery(name = "user_doctor_availble", procedureName =
		// "user_doctor_availble", parameters = {
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "time1", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "workday", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorId", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type =
		// String.class) }),
		// // add consultant
		// @NamedStoredProcedureQuery(name = "user_consultant_add", procedureName =
		// "user_consultant_add", parameters = {
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_datefrom", type
		// = String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_caspaper", type
		// = String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_opdid", type =
		// Integer.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_timefrom", type
		// = String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_doctor", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_notes", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_hospitalname",
		// type = String.class)}),
		// // view consultant
		// @NamedStoredProcedureQuery(name = "user_consultationView", procedureName =
		// "user_consultationView", parameters = {}),
		// @NamedStoredProcedureQuery(name = "user_view_exclude_month", procedureName =
		// "user_view_exclude_month", parameters = {}),

		////////////////////////////////////////////////// base entity
		////////////////////////////////////////////////// CONSULTANT////////////////////////////////////////////////////
		// add consultant
		@NamedStoredProcedureQuery(name = "user_consultant_add", procedureName = "user_consultant_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_datefrom", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_timefrom", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_doctor", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_notes", type = String.class) }),
		// view consultant
		@NamedStoredProcedureQuery(name = "user_consultationView", procedureName = "user_consultationView", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "user_view_exclude_month", procedureName = "user_view_exclude_month", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		// consultant doctor list
		@NamedStoredProcedureQuery(name = "user_consultant_doctorlist", procedureName = "user_consultant_doctorlist", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "searchvalue", type = String.class) }),
		// get doctor avaible
		@NamedStoredProcedureQuery(name = "user_doctor_date_time", procedureName = "user_doctor_date_time", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type = String.class) }),
		// /gettimeslot
		@NamedStoredProcedureQuery(name = "user_consultant_all_time_slot", procedureName = "user_consultant_all_time_slot", parameters = {}),

		// time-interval

		@NamedStoredProcedureQuery(name = "get_time_interval_list", procedureName = "get_time_interval_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bookdate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromtime", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "totime", type = String.class), }),
		// get doctor profile

		@NamedStoredProcedureQuery(name = "view_dcotor_consultant_profile", procedureName = "view_dcotor_consultant_profile", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "useraccount", type = String.class), }),
		// set doctor rating

		@NamedStoredProcedureQuery(name = "user_consultant_set_rating", procedureName = "user_consultant_set_rating", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "ratingid", type = String.class), }),
		// patient lab test
		@NamedStoredProcedureQuery(name = "user_patient_test_details", procedureName = "user_patient_test_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),

		// patient lab test
		@NamedStoredProcedureQuery(name = "user_patient_details_test_reeport", procedureName = "user_patient_details_test_reeport", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),
		// patient test download
		@NamedStoredProcedureQuery(name = "user_patient_test_details_download", procedureName = "user_patient_test_details_download", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testdate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_patient_test_names_pdf", procedureName = "user_patient_test_names_pdf", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "username", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testdate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_patient_test_names_groupby_pdf", procedureName = "user_patient_test_names_groupby_pdf", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "groupname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "username", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testdate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_patient_test_names", procedureName = "user_patient_test_names", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "username", type = String.class) }),
		@NamedStoredProcedureQuery(name = "user_patient_test_names_groupby", procedureName = "user_patient_test_names_groupby", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "groupname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "username", type = String.class) }),
		// get chemist list
		@NamedStoredProcedureQuery(name = "patient_get_chemist_list", procedureName = "patient_get_chemist_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_place", type = String.class), }),
		// REQUEST ADD chemist
		@NamedStoredProcedureQuery(name = "patient_chemist_request_add", procedureName = "patient_chemist_request_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_values", type = String.class), }),
		// Request mdcn list
		@NamedStoredProcedureQuery(name = "patient_get_request_mdcn_list", procedureName = "patient_get_request_mdcn_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		// Request mdcn list
		@NamedStoredProcedureQuery(name = "patient_get_request_lab_list", procedureName = "patient_get_request_lab_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		/*
		 * Dashboard Profile.....By Rasmita
		 * 
		 */
		@NamedStoredProcedureQuery(name = "patient_dashboard_profile_bloodgroup", procedureName = "patient_dashboard_profile_bloodgroup", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dashboardID", type = String.class) }),

		/*
		 * Dashboard Insurance
		 * 
		 */
		@NamedStoredProcedureQuery(name = "dashboard_Insurancet", procedureName = "dashboard_Insurancet", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dashboardID", type = String.class) }),
		/*
		 * Dashboard medicals Condition
		 * 
		 */
		@NamedStoredProcedureQuery(name = "dashboard_medical_condition", procedureName = "dashboard_medical_condition", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dashboardID", type = String.class) }),
		/*
		 * Dashboard Family Doctors
		 * 
		 */
		@NamedStoredProcedureQuery(name = "dashboard_family_doctors", procedureName = "dashboard_family_doctors", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dashboardID", type = String.class) }),
		/*
		 * Dashboard Medication
		 * 
		 */
		@NamedStoredProcedureQuery(name = "dashboard_medication", procedureName = "dashboard_medication", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dashboardID", type = String.class) }),
		/*
		 * Dashboard Emergency Contact
		 * 
		 */
		@NamedStoredProcedureQuery(name = "patient_editDashBoardEmergencyContact", procedureName = "patient_editDashBoardEmergencyContact", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dashboardID", type = String.class) }),

		/*
		 * Dashboard TestReport
		 * 
		 */
		@NamedStoredProcedureQuery(name = "dashboard_test_report", procedureName = "dashboard_test_report", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dashboardID", type = String.class) }),
		/*
		 * Dashboard Allergy
		 * 
		 */
		@NamedStoredProcedureQuery(name = "patient_dash_board_allergy", procedureName = "patient_dash_board_allergy", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dashboardID", type = String.class) }),

		/*
		 * Dashboard Appointment
		 * 
		 */
		@NamedStoredProcedureQuery(name = "dashboard_appointment", procedureName = "dashboard_appointment", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dashboardID", type = String.class) }),

		/*
		 * Dashboard Medication
		 * 
		 */
		@NamedStoredProcedureQuery(name = "dashboard_appointment_medication", procedureName = "dashboard_appointment_medication", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dashboardID", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_count_appointment", procedureName = "patient_count_appointment", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dashboardid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "ehealth_state_list", procedureName = "ehealth_state_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "ehealth_district_list", procedureName = "ehealth_district_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = Integer.class) }),

		// Add IMUNIZATION

		@NamedStoredProcedureQuery(name = "imunization_add", procedureName = "imunization_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_imunizationId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_startDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_status", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pescribedby", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_imunizationdetails", type = String.class),

		}),

		// MODIFY IMUNIZATION

		@NamedStoredProcedureQuery(name = "imunization_modify", procedureName = "imunization_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_slNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_imunizationId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_imunizationdetails", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_startDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pescribedby", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_status", type = String.class),

		}),

		/*
		 * Imunization Edit
		 * 
		 */
		@NamedStoredProcedureQuery(name = "edit_patient_imunization", procedureName = "edit_patient_imunization", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patids", type = String.class) }),

		/**
		 * for patient immunization --------By SILPA
		 */
		@NamedStoredProcedureQuery(name = "patient_immunization_type", procedureName = "patient_immunization_type", parameters = {}),

		@NamedStoredProcedureQuery(name = "patient_immunization_view", procedureName = "patient_immunization_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patid", type = String.class) }),

		/**
		 * for User Login-------
		 */

		@NamedStoredProcedureQuery(name = "getLogInDetails", procedureName = "get_login_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_username", type = String.class) }),
		@NamedStoredProcedureQuery(name = "getUserMenu", procedureName = "get_user_menu", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "roles", type = String.class) }),
		@NamedStoredProcedureQuery(name = "getUserFunction", procedureName = "get_user_function", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "roles", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "moduleid", type = String.class) }),
		/*
		 * patient details........By Manmayee
		 */
		@NamedStoredProcedureQuery(name = "user_edit_patient_details", procedureName = "user_edit_patient_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_edit_patient_emercontact_details", procedureName = "user_edit_patient_emercontact_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_edit_patient_famdoc_details", procedureName = "user_edit_patient_famdoc_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "user_patient_emercontact_edit", procedureName = "user_patient_emercontact_edit", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "emerContactId", type = Integer.class) }),

		@NamedStoredProcedureQuery(name = "user_patient_dist_list", procedureName = "user_patient_dist_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = Integer.class) }),

		@NamedStoredProcedureQuery(name = "user_edit_patient_vitalsign_details", procedureName = "user_edit_patient_vitalsign_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_patient_allername_drpdwn_details", procedureName = "user_patient_allername_drpdwn_details", parameters = {}),

		@NamedStoredProcedureQuery(name = "user_patient_allertype_drpdwn_details", procedureName = "user_patient_allertype_drpdwn_details", parameters = {}),

		// @NamedStoredProcedureQuery(name = "user_patirnt_detaails_alergy_add",
		// procedureName = "user_patirnt_detaails_alergy_add", parameters = {}),

		@NamedStoredProcedureQuery(name = "user_patient_bname_drpdwn_details", procedureName = "user_patient_bname_drpdwn_details", parameters = {}),

		@NamedStoredProcedureQuery(name = "user_patient_details_alergy_add", procedureName = "user_patient_details_alergy_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_alernm", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_alertype", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_alerseverty", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_alerrect", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_alerupdatedby", type = String.class) }),

//bio medical add and modify
		@NamedStoredProcedureQuery(name = "user_patient_details_biomedical_add", procedureName = "user_patient_details_biomedical_add", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_bioname", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_biorection", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_imdate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_patient_details_biomedical_modify", procedureName = "user_patient_details_biomedical_modify", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_slno", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_bioname", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_biorection", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_imdate", type = String.class) }),

		/*
		 * modify vitals sign
		 */

		@NamedStoredProcedureQuery(name = "patient_details_vitals_modify", procedureName = "patient_details_vitals_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value1", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value2", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value3", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value4", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value5", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value6", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value7", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value8", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value9", type = Double.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value10", type = Double.class) }),

		/*
		 * add vitals sign
		 */

		@NamedStoredProcedureQuery(name = "patient_details_vitals_add", procedureName = "patient_details_vitals_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value1", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value2", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value3", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value4", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value5", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value6", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value7", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value8", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "actual_value9", type = Double.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_ck", type = String.class) }),

		/* save emergency contact */

		@NamedStoredProcedureQuery(name = "patient_details_emercontact_add", procedureName = "patient_details_emercontact_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_ename", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_erelatoion", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_emobno", type = String.class) }),

		/* update emergency contact */

		@NamedStoredProcedureQuery(name = "patient_details_emercontact_update", procedureName = "patient_details_emercontact_update", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_puserid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_ename", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_erelatoion", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_emobno", type = String.class) }),

		// family doctor Add*/

		@NamedStoredProcedureQuery(name = "patient_details_famdoc_add", procedureName = "patient_details_famdoc_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_ename", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_especiality", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_emobno", type = String.class) }),

		/* Update Family Doctor */

		@NamedStoredProcedureQuery(name = "patient_details_familyDoctor_update", procedureName = "patient_details_familyDoctor_update", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_puserid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_ename", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_especiality", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_emobno", type = String.class) }),

		/* save identification */

		@NamedStoredProcedureQuery(name = "patient_details_identification_modify", procedureName = "patient_details_identification_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pan", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pass", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_aadhra", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_votr", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lAuth", type = String.class) }),

		/* save contact */
		@NamedStoredProcedureQuery(name = "patient_details_contact_modify", procedureName = "patient_details_contact_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_add", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_phn", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pemail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dist", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_city", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_zipcode", type = String.class) }),

		/* save education */
		@NamedStoredProcedureQuery(name = "user_patient_details_education_modify", procedureName = "user_patient_details_education_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_qual", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_spl", type = String.class) }),

		/* save family details */

		@NamedStoredProcedureQuery(name = "patient_details_familydtl_add", procedureName = "patient_details_familydtl_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_famrltn", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_famHealthId", type = String.class), }),
		/* delete family details */

		@NamedStoredProcedureQuery(name = "patient_details_familydtl_delete", procedureName = "patient_details_familydtl_delete", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "slno", type = String.class) }),
		/* delete emergency details */

		@NamedStoredProcedureQuery(name = "patient_details_emercontact_delete", procedureName = "patient_details_emercontact_delete", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "slno", type = String.class) }),
		/* delete family doctor */

		@NamedStoredProcedureQuery(name = "patient_details_familydoctor_delete", procedureName = "patient_details_familydoctor_delete", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "slno", type = String.class) }),
		/* update family details */

		@NamedStoredProcedureQuery(name = "patient_details_familydtl_update", procedureName = "patient_details_familydtl_update", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_slno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_famrltn", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_famHealthId", type = String.class), }),

		/* save personal */

		@NamedStoredProcedureQuery(name = "patient_details_personal_modify", procedureName = "patient_details_personal_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_img", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_bld", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_age", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_gen", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mart", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_oct", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_view_patient_details_education", procedureName = "user_view_patient_details_education", parameters = {}),

		@NamedStoredProcedureQuery(name = "user_patient_emercontact_drpdwn_details", procedureName = "user_patient_emercontact_drpdwn_details", parameters = {}),
		@NamedStoredProcedureQuery(name = "user_patient_famdoc_drpdwn_details", procedureName = "user_patient_famdoc_drpdwn_details", parameters = {}),

		@NamedStoredProcedureQuery(name = "user_view_patient_details_alergy", procedureName = "user_view_patient_details_alergy", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "user_view_patient_details_familydts", procedureName = "user_view_patient_details_familydts", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_view_patient_details_biomedical", procedureName = "user_view_patient_details_biomedical", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "user_autoSearch_profile_familyList_list", procedureName = "user_autoSearch_profile_familyList_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "searchValue", type = String.class) }),

		/*
		 * edit patient contact details
		 *
		 */
		@NamedStoredProcedureQuery(name = "patient_edit_contact_deatils", procedureName = "patient_edit_contact_deatils", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patid", type = String.class) }),

		/*
		 * dm dashboard
		 */
		/*
		 * @NamedStoredProcedureQuery(name = "dm_dashboard_view_count", procedureName =
		 * "dm_dashboard_view_count", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "supId", type =
		 * String.class) }),
		 * 
		 * @NamedStoredProcedureQuery(name = "dm_dashboard_get_idd", procedureName =
		 * "dm_dashboard_get_idd", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "collectorid", type
		 * = String.class) }),
		 */
		/*********************************
		 * DM Dashboard
		 *************************************/
		/*
		 * Doctor profile by manmayee
		 * 
		 * 
		 * Doctor Profile
		 * 
		 */
		@NamedStoredProcedureQuery(name = "doctor_edit_profile", procedureName = "doctor_edit_profile", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctOrId", type = String.class) }),
		@NamedStoredProcedureQuery(name = "doctor_edit_profile_main", procedureName = "doctor_edit_profile_main", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctOrId", type = String.class) }),

		/*
		 * Doctor Profile Identification
		 * 
		 */
		@NamedStoredProcedureQuery(name = "doctor_edit_identification", procedureName = "doctor_edit_identification", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctOrId", type = String.class) }),

		/*
		 * Doctor Home Address Edit
		 * 
		 */
		@NamedStoredProcedureQuery(name = "doctor_edit_home_address", procedureName = "doctor_edit_home_address", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctOrId", type = String.class) }),

		/*
		 * Doctor Home Address View
		 * 
		 */
		@NamedStoredProcedureQuery(name = "doctor_view_home_address", procedureName = "doctor_view_home_address", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctOrId", type = String.class) }),
		// MODIFY DOCTOR IDENTIFICATION

		@NamedStoredProcedureQuery(name = "doctor_identification_modify", procedureName = "doctor_identification_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_doctorId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_imaNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_panCardNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_passportNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_adharNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_voterCardNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_licenseNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_licenseAuthority", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_digitalSign", type = String.class), }),

		// MODIFY DOCTOR CONTACT DETAILS

		@NamedStoredProcedureQuery(name = "doctor_contact_details_modify", procedureName = "doctor_contact_details_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_doctorId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_district", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_city", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_address", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_zipCode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_office", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_email", type = String.class), }),
		/*
		 * Doctor Attachment
		 * 
		 */
		@NamedStoredProcedureQuery(name = "doctor_view_document_attachment", procedureName = "doctor_view_document_attachment", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "d_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "r_id", type = String.class) }),
		/*
		 * Doctor details for attachment
		 * 
		 */
		@NamedStoredProcedureQuery(name = "doctor_view_details", procedureName = "doctor_view_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "drid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "roleid", type = String.class) }),
		/*
		 * Doctor Document Upload
		 */
		@NamedStoredProcedureQuery(name = "doctor_profile_document_upload_add", procedureName = "doctor_profile_document_upload_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_documentupload", type = String.class), }),

		/*
		 * Doctor Document Download
		 */
		@NamedStoredProcedureQuery(name = "doctor_document_upload", procedureName = "doctor_document_upload", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patid", type = String.class) }),

		/*
		 * Patient Ambulance Request Manmayee
		 */

		@NamedStoredProcedureQuery(name = "patient_autoserach_ambulance_owner", procedureName = "patient_autoserach_ambulance_owner", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "searchValue", type = String.class) }),
		/*
		 * view Patient Ambulance Request
		 */
		@NamedStoredProcedureQuery(name = "patient_ambulance_request_view", procedureName = "patient_ambulance_request_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "place", type = String.class) }),

		/*
		 * ' Save Ambulance Patient Request by Manmayee
		 */

		@NamedStoredProcedureQuery(name = "patient_ambulance_request_save", procedureName = "patient_ambulance_request_save", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_ambid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_ambname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_ftmdest", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_todest", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patnote", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dateid", type = String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_status", type =
		// String.class),
		}),

		/*
		 * View Uhid No List by Manmayee
		 */
		@NamedStoredProcedureQuery(name = "doctor_uhidno_list", procedureName = "doctor_uhidno_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		/*
		 * autosearch for doctor/reception list
		 */
		@NamedStoredProcedureQuery(name = "user_autoSearch_doctor_reception_list", procedureName = "user_autoSearch_doctor_reception_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "searchValue", type = String.class) }),

		/*
		 * Share Appointment Save
		 */
		/*
		 * @NamedStoredProcedureQuery(name = "post_share_appointment_api", procedureName
		 * = "post_share_appointment_api", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "drid", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "refdrid", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "notes", type =
		 * String.class) }),
		 */

		/*
		 * @NamedStoredProcedureQuery(name = "dm_dashboard_view_patientDetails",
		 * procedureName = "dm_dashboard_view_patientDetails", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "countryId", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type
		 * = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type =
		 * String.class) }),
		 */

		/*
		 * dm dashboard ------ By Amar
		 */
		/* Age wise total test */
		@NamedStoredProcedureQuery(name = "dm_dashboard_view_agewisetotaltest", procedureName = "dm_dashboard_view_agewisetotaltest", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class) }),

		/* Area wise total test */
		@NamedStoredProcedureQuery(name = "dm_dashboard_view_areawisetotaltest", procedureName = "dm_dashboard_view_areawisetotaltest", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class) }),
		/* Disease wise total abnormal */
		@NamedStoredProcedureQuery(name = "dm_dashboard_view_diseasewisetotalabnormal", procedureName = "dm_dashboard_view_diseasewisetotalabnormal", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class) }),

		/* Disease wise total High Risk */
		@NamedStoredProcedureQuery(name = "dm_dashboard_view_diseasewisetotalhighrisk", procedureName = "dm_dashboard_view_diseasewisetotalhighrisk", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class) }),
		/*
		 * dm dashboard------Deepak
		 */
		@NamedStoredProcedureQuery(name = "dm_dashboard_view_total_checkupNormalAbnormal", procedureName = "dm_dashboard_view_total_checkupNormalAbnormal", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_view_total_checkupMaleFemale", procedureName = "dm_dashboard_view_total_checkupMaleFemale", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_view_total_checkupAreaWise", procedureName = "dm_dashboard_view_total_checkupAreaWise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class) }),
		@NamedStoredProcedureQuery(name = "dm_dashboard_genderwise_disease", procedureName = "dm_dashboard_genderwise_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtid", type = String.class) }),

		/*
		 * dm dashboard------Priyanka
		 */
		@NamedStoredProcedureQuery(name = "dm_dashboard_view_total_areawisenormal", procedureName = "dm_dashboard_view_total_areawisenormal", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "dm_dashboard_view_total_areawisehighrisk", procedureName = "dm_dashboard_view_total_areawisehighrisk", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type = String.class) }),

		/*
		 * cm dashboard by priyanka
		 */
		@NamedStoredProcedureQuery(name = "cm_dashboard_view_count", procedureName = "cm_dashboard_view_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class), }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_get_idd", procedureName = "cm_dashboard_get_idd", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "cmid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "cm_dashboard_view_patientDetails", procedureName = "cm_dashboard_view_patientDetails", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "typeId", type = String.class) }),
		/* Age wise total test */
		@NamedStoredProcedureQuery(name = "cm_dashboard_view_agewisetotaltest", procedureName = "cm_dashboard_view_agewisetotaltest", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class) }),
		/* Area wise total test */
		@NamedStoredProcedureQuery(name = "cm_dashboard_view_areawisetotaltest", procedureName = "cm_dashboard_view_areawisetotaltest", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class) }),

		/* Disease wise total High Risk */
		@NamedStoredProcedureQuery(name = "cm_dashboard_view_diseasewisetotalhighrisk", procedureName = "cm_dashboard_view_diseasewisetotalhighrisk", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class) }),
		/* Disease wise total abnormal */
		@NamedStoredProcedureQuery(name = "cm_dashboard_view_diseasewisetotalabnormal", procedureName = "cm_dashboard_view_diseasewisetotalabnormal", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class) }),
		/* checkupMaleFemale */
		@NamedStoredProcedureQuery(name = "cm_dashboard_view_total_checkupMaleFemale", procedureName = "cm_dashboard_view_total_checkupMaleFemale", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_view_total_checkupNormalAbnormal", procedureName = "cm_dashboard_view_total_checkupNormalAbnormal", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class) }),
		@NamedStoredProcedureQuery(name = "cm_dashboard_view_total_checkupAreaWise", procedureName = "cm_dashboard_view_total_checkupAreaWise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class) }),
		@NamedStoredProcedureQuery(name = "cm_dashboard_view_total_areawisenormal", procedureName = "cm_dashboard_view_total_areawisenormal", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class) }),
		@NamedStoredProcedureQuery(name = "cm_dashboard_view_total_areawisehighrisk", procedureName = "cm_dashboard_view_total_areawisehighrisk", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class) }),

		/**
		 * for Malaysia Dashboard --------By Rasmita
		 */

		@NamedStoredProcedureQuery(name = "pm_dashboard_view_count", procedureName = "pm_dashboard_view_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryId", type = String.class), }),

		@NamedStoredProcedureQuery(name = "pm_dashboard_get_idd", procedureName = "pm_dashboard_get_idd", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pmid", type = String.class) }),

		/*
		 * View doctor Details(Medication)----- by satabdee
		 */

		@NamedStoredProcedureQuery(name = "current_doctor_details", procedureName = "current_doctor_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = String.class) }),

		/*
		 * View prescription details based on dr_id and date (Medication)----- by
		 * satabdee
		 */

		@NamedStoredProcedureQuery(name = "current_doctor_prescription_details", procedureName = "current_doctor_prescription_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dr_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "prescr_date", type = String.class) }),

		/*
		 * View doctor patient Details(Medication)----- by satabdee
		 */

		@NamedStoredProcedureQuery(name = "doctor_patient_details", procedureName = "doctor_patient_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = BigInteger.class) }),

		/*
		 * Auto search medicine Details(Medication)----- by satabdee
		 */

		@NamedStoredProcedureQuery(name = "doctor_autosearch_medicine_list", procedureName = "doctor_autosearch_medicine_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "searchValue", type = String.class) }),

		/*
		 * for patient ehealthcard --------By satabdee
		 */

		@NamedStoredProcedureQuery(name = "user_ehealthcard_details", procedureName = "user_ehealthcard_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patid", type = String.class) }),

		/*
		 * Add medicine Details (Medication)----- by satabdee
		 * 
		 */

		@NamedStoredProcedureQuery(name = "doctor_patient_prescription_details", procedureName = "doctor_patient_prescription_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mapid", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_medname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_medtype", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fromdate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_todate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_morning", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_afternoon", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_evening", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_remarks", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_drId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_appno", type = String.class), }),
		/*
		 * Medicine type drop down (Medication)----- by satabdee
		 * 
		 */
		@NamedStoredProcedureQuery(name = "doctor_medicineType_list", procedureName = "doctor_medicineType_list", parameters = {}),

		/*
		 * Auto search test name with group Details(Medication)----- by satabdee
		 */

		@NamedStoredProcedureQuery(name = "doctor_autosearch_test_list", procedureName = "doctor_autosearch_test_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "searchValue", type = String.class) }),

		/*
		 * Add test Details (Medication)----- by satabdee
		 */
		@NamedStoredProcedureQuery(name = "doctor_patient_test_details", procedureName = "doctor_patient_test_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_testname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_testgroup", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_remarks", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_drid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_appno", type = String.class), }),
		/*
		 * Doctor view test details (Medication)----- by satabdee
		 * 
		 */
		@NamedStoredProcedureQuery(name = "patient_medication_test_view", procedureName = "patient_medication_test_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class), }),

		/*
		 * Login Details
		 * 
		 */

		@NamedStoredProcedureQuery(name = "patient_login_details", procedureName = "patient_login_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		/*
		 * Patient History
		 * 
		 */
		// Major Illness
		@NamedStoredProcedureQuery(name = "patient_history_view", procedureName = "patient_history_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pid", type = String.class) }),

		/*
		 * Major Surgery
		 * 
		 */

		@NamedStoredProcedureQuery(name = "patient_major_surgery", procedureName = "patient_major_surgery", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pid", type = String.class) }),

		/*
		 * Medical Condition
		 * 
		 */

		@NamedStoredProcedureQuery(name = "patient_medical_condition", procedureName = "patient_medical_condition", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pId", type = String.class) }),
		// Smoking List

		@NamedStoredProcedureQuery(name = "get_patient_smoking_list", procedureName = "get_patient_smoking_list", parameters = {}),

		/*
		 * Alcohol List
		 * 
		 */

		@NamedStoredProcedureQuery(name = "get_patient_alcohol_list", procedureName = "get_patient_alcohol_list", parameters = {}),

		/*
		 * Add PatientLifeStyle History
		 */
		@NamedStoredProcedureQuery(name = "patient_life_style_history_add", procedureName = "patient_life_style_history_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_smokingId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_alcoholId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_diet", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_exercise", type = String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_occupation",
				// type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pets", type = String.class) }),
		/*
		 * Modify Patient LifeStyle History
		 * 
		 */
		@NamedStoredProcedureQuery(name = "patient_life_style_history_modify", procedureName = "patient_life_style_history_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_smokingId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_alcoholId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_diet", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_exercise", type = String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_occupation",
				// type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pets", type = String.class) }),

		/*
		 * view PatientLifeStyle History
		 */
		@NamedStoredProcedureQuery(name = "user_edit_patient_life_style", procedureName = "user_edit_patient_life_style", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = String.class) }),

		// Health Check Up

		@NamedStoredProcedureQuery(name = "lab_health_checkup_add", procedureName = "lab_health_checkup_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientIds", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getAppointmentDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getAppointmentTime", type = String.class), }),

		/*
		 * Health Check Up View
		 * 
		 */

		@NamedStoredProcedureQuery(name = "view_health_checkup", procedureName = "view_health_checkup", parameters = {}),

		// patient lab test
		// @NamedStoredProcedureQuery(name = "user_patient_test_details", procedureName
		// = "user_patient_test_details", parameters = {
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type =
		// String.class) }),

		/*
		 * Treatment Tracker
		 * 
		 */

		@NamedStoredProcedureQuery(name = "patient_treatment_tracker", procedureName = "patient_treatment_tracker", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pId", type = String.class) }),
		/*
		 * / * Insurance View
		 * 
		 */

		@NamedStoredProcedureQuery(name = "patient_insurance_view", procedureName = "patient_insurance_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		/*
		 * Insurance Edit
		 * 
		 */
		@NamedStoredProcedureQuery(name = "edit_patient_insurance", procedureName = "edit_patient_insurance", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "insuranceID", type = String.class) }),

		// ADD INSURANCE

		@NamedStoredProcedureQuery(name = "insurance_add", procedureName = "insurance_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_uniqueid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientIds", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_insuranceCompany", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_insuranceType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_healthInsuranceType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_thirdPartyAdmin", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_policyNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_premiumAmount", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_policyStartDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_policyEndDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_totalInsuranceAmount", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_sumAssuredAmount", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_premiumDueDate", type = String.class), }),

		@NamedStoredProcedureQuery(name = "insurance_add_document", procedureName = "insurance_add_document", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_uniqueid", type = String.class), }),
		@NamedStoredProcedureQuery(name = "insurance_add_nominee_dtls", procedureName = "insurance_add_nominee_dtls", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_uniqueid", type = String.class), }),

		// MODIFY INSURANCE

		@NamedStoredProcedureQuery(name = "insurance_modify_document", procedureName = "insurance_modify_document", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_uniqueid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_insuranceID", type = String.class), }),
		@NamedStoredProcedureQuery(name = "insurance_modify_nominee_dtls", procedureName = "insurance_modify_nominee_dtls", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_uniqueid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_insuranceID", type = String.class), }),

		@NamedStoredProcedureQuery(name = "insurance_modify", procedureName = "insurance_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_isurnceno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientIds", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_insuranceCompany", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_insuranceType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_healthInsuranceType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_thirdPartyAdmin", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_policyNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_premiumAmount", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_policyStartDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_policyEndDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_totalInsuranceAmount", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_sumAssuredAmount", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_premiumDueDate", type = String.class), }),

		@NamedStoredProcedureQuery(name = "patient_family_details", procedureName = "patient_family_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "doctor_getAll_patient", procedureName = "doctor_getAll_patient", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "doctor_patient_details_by_id", procedureName = "doctor_patient_details_by_id", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "doctor_update_patient_details_by_id", procedureName = "doctor_update_patient_details_by_id", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_status", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "note", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "opdid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "doctor_booking_count", procedureName = "doctor_booking_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type = String.class) }),
		// doctor dashboard
		@NamedStoredProcedureQuery(name = "doctor_dashboardbooking_count", procedureName = "doctor_dashboardbooking_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class) }),
		@NamedStoredProcedureQuery(name = "doctor_dashboard_table", procedureName = "doctor_dashboard_table", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class) }),
		@NamedStoredProcedureQuery(name = "doctor_action_list", procedureName = "doctor_action_list", parameters = {}),
		@NamedStoredProcedureQuery(name = "doctor_dashboardpiechart_count", procedureName = "doctor_dashboardpiechart_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "doctor_user_password_by_id", procedureName = "doctor_user_password_by_id", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "id", type = String.class) }),

		// chemist section by deepak start
		// for chemist dashboard procedureQuery

		@NamedStoredProcedureQuery(name = "chemist_dashboard", procedureName = "total_precription", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_prescription_view", procedureName = "patient_prescription_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class) }),

		// for ajax calling to view all prescription

		@NamedStoredProcedureQuery(name = "patient_prescription_model", procedureName = "patient_prescription_model", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "orderid", type = String.class) }), // for
																												// ajax
																												// calling
																												// to
																												// save
																												// status
																												// of
																												// chemist

		@NamedStoredProcedureQuery(name = "chemist_save_medicine_status", procedureName = "chemist_save_medicine_status", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_status", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_orderid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_genderwise_patientno", procedureName = "cm_dashboard_genderwise_patientno", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),
		@NamedStoredProcedureQuery(name = "cm_dashboard_areawise_patientno", procedureName = "cm_dashboard_areawise_patientno", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),
		@NamedStoredProcedureQuery(name = "cm_dashboard_agewise_healthcheckup", procedureName = "cm_dashboard_agewise_healthcheckup", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),
		@NamedStoredProcedureQuery(name = "cm_dashboard_genderwise_disease", procedureName = "cm_dashboard_genderwise_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),
		@NamedStoredProcedureQuery(name = "cm_dashboard_riskwise_patientno", procedureName = "cm_dashboard_riskwise_patientno", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),
		@NamedStoredProcedureQuery(name = "cm_dashboard_phcwise_patientno", procedureName = "cm_dashboard_phcwise_patientno", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_checkup_status", procedureName = "cm_dashboard_checkup_status", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_areawise_highrisk", procedureName = "cm_dashboard_areawise_highrisk", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_diseasewise_total", procedureName = "cm_dashboard_diseasewise_total", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_disease_trand", procedureName = "cm_dashboard_disease_trand", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_bp", procedureName = "cm_dashboard_total_bp", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_total_bmi", procedureName = "cm_dashboard_total_bmi", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// for cm_dashboard

		@NamedStoredProcedureQuery(name = "cm_dashboard_count_test_details", procedureName = "cm_dashboard_count_test_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// For cm dashboard
		@NamedStoredProcedureQuery(name = "cm_dashboard_total_heart_sugar_disease", procedureName = "cm_dashboard_total_heart_sugar_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),
		// For cm dashboard
		@NamedStoredProcedureQuery(name = "cm_dashboard_total_heart_myeloma_disease", procedureName = "cm_dashboard_total_heart_myeloma_disease", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "cm_dashboard_risk_wise_count", procedureName = "cm_dashboard_risk_wise_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "diease", type = String.class) }),
		@NamedStoredProcedureQuery(name = "cm_dashboard_disease_list", procedureName = "cm_dashboard_disease_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class) }),

		// Ambulance by priyanka
		@NamedStoredProcedureQuery(name = "ambulance_dashboard_table", procedureName = "ambulance_dashboard_table", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class) }),
		@NamedStoredProcedureQuery(name = "save_ambulance_status", procedureName = "save_ambulance_status", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_order", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_status", type = String.class) }),
		@NamedStoredProcedureQuery(name = "ambulance_patient_details_by_id", procedureName = "ambulance_patient_details_by_id", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "ambulance_dashboard_count", procedureName = "ambulance_dashboard_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		// chemist section by deepak end
		/* rest api call */
		// @NamedStoredProcedureQuery(name = "userSelfRegistrationAPI", procedureName =
		// "user_selfregistration_mobile_api", parameters = {
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "regid", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "patname", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "patlname", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "patmobile", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "profileimage",
		// type = String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "patage", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "ageyears", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "patdob", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "patgender", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "enteredby", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "ttl", type =
		// String.class) }),

		// by nimrmal opdmaster

		/*
		 * doctor opd view
		 */
		@NamedStoredProcedureQuery(name = "doctor_opd_details_view", procedureName = "doctor_opd_details_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctor_id", type = String.class) }),

		/*
		 * Opd Details Edit
		 * 
		 */
		@NamedStoredProcedureQuery(name = "doctor_opd_details_edit", procedureName = "doctor_opd_details_edit", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "opdid", type = String.class) }),
		/*
		 * Opd Details Delete
		 * 
		 */
		@NamedStoredProcedureQuery(name = "doctor_opd_details_delete", procedureName = "doctor_opd_details_delete", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "opdid", type = String.class) }),
		/** Opd master details add **/
		@NamedStoredProcedureQuery(name = "doctor_opd_details_add", procedureName = "doctor_opd_details_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "d_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "d_opddate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "d_opdfromtime", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "d_opdtotime", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "d_opdremarks", type = String.class) }),
		/* ***Opd master details update **/
		@NamedStoredProcedureQuery(name = "doctor_opd_details_update", procedureName = "doctor_opd_details_update", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "d_opdid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "d_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "d_opddate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "d_opdfromtime", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "d_opdtotime", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "d_opdremarks", type = String.class) }),
		/* doctor my patient view */
		@NamedStoredProcedureQuery(name = "doctor_view_my_patient", procedureName = "doctor_view_my_patient", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type = String.class) }),

		/*
		 * @NamedStoredProcedureQuery(name = "userSelfRegistrationAPI", procedureName =
		 * "user_selfregistration_mobile_api", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "regid", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "patname", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "patlname", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "patmobile", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "profileimage",
		 * type = String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "patage", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "ageyears", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "patdob", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "patgender", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "enteredby", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "ttl", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "dist", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "city", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "qrcode", type =
		 * String.class) }),
		 */

		@NamedStoredProcedureQuery(name = "userSelfRegistrationAPI", procedureName = "user_selfregistration_mobile_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patlname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patmobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "profileimage", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patage", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "ageyears", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patdob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patgender", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "enteredby", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "ttl", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "city", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "qrcode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhauthmethod", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhahealthid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhaname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhagender", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhadob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhastate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhadist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhamobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhaprofimg", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "healthId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhaarNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "platform", type = String.class), }),
		
		@NamedStoredProcedureQuery(name = "userSelfRegistrationAPICBHI", procedureName = "user_selfregistration_mobile_api_cbhi", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patlname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patmobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "profileimage", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patage", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "ageyears", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patdob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patgender", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "enteredby", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "ttl", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "city", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "qrcode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhauthmethod", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhahealthid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhaname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhagender", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhadob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhastate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhadist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhamobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhaprofimg", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "healthId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhaarNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "platform", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "cb_userId", type = String.class),
				}),

		@NamedStoredProcedureQuery(name = "userPathologistRegistrationAPI", procedureName = "user_pathologistregistration_mobile_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patlname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patmobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "profileimage", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patage", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "ageyears", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patdob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patgender", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "enteredby", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "ttl", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dist", type = String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "city", type =
				// String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "qrcode", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhauthmethod", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhahealthid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhaname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhagender", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhadob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhastate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhadist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhamobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "abhaprofimg", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhaarNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "height", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "healthId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "weight", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "platform", type = String.class), }),

		@NamedStoredProcedureQuery(name = "getPatientDetailsAPI", procedureName = "get_patient_details_mobile_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "update_profile_image_api", procedureName = "update_profile_image_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "profileimage", type = String.class) }),
		/* 26 */
		@NamedStoredProcedureQuery(name = "patient_mobile_number_exist", procedureName = "patient_mobile_number_exist", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mobile", type = String.class) }),
		/* 27 */
		@NamedStoredProcedureQuery(name = "patient_aadhar_number_exist", procedureName = "patient_aadhar_number_exist", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhar", type = String.class) }),
		/* 28 */
		@NamedStoredProcedureQuery(name = "get_hospital_for_doc_app", procedureName = "get_hospital_for_doc_app", parameters = {}),
		/* 29 */
		@NamedStoredProcedureQuery(name = "patient_emergency_contact_exist", procedureName = "patient_emergency_contact_exist", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		/* 30 */
		@NamedStoredProcedureQuery(name = "patient_family_doctor_exist", procedureName = "patient_family_doctor_exist", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		/* 31 */
		@NamedStoredProcedureQuery(name = "hospital_for_appointment", procedureName = "hospital_for_appointment", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctor", type = String.class) }),

		/* 12-08-2021 */
		/* 32 */
		@NamedStoredProcedureQuery(name = "doctorAvailableByDate", procedureName = "doctor_available_by_date", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctor", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class) }),
		/* 33 */
		@NamedStoredProcedureQuery(name = "doctorAvailableByTime", procedureName = "doctor_available_by_time", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctor", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "time", type = String.class) }),
		/* 34 */
		@NamedStoredProcedureQuery(name = "get_casepaper_no", procedureName = "get_casepaper_no", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		/* 36 */
		@NamedStoredProcedureQuery(name = "post_doctor_appointment", procedureName = "post_doctor_appointment", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_datefrom", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_caspaper", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_opdid", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_timefrom", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_doctor", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_notes", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_hospitalname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_apptype", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_consultationprice", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_platform", type = String.class) }),

		@NamedStoredProcedureQuery(name = "post_thyrocare_details", procedureName = "post_thyrocare_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_uid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_responsedata", type = String.class), }),
		@NamedStoredProcedureQuery(name = "get_user_thyroorder_list", procedureName = "get_user_thyroorder_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_uid", type = String.class), }),
		@NamedStoredProcedureQuery(name = "update_user_thyroCancel_List", procedureName = "update_user_thyroCancel_List", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_uid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_oid", type = String.class), }),

		/* 37 */
		/*
		 * @NamedStoredProcedureQuery(name = "get_user_appointment_list", procedureName
		 * = "get_user_appointment_list", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type =
		 * String.class) }),
		 * 
		 * 
		 */

		/* 06-09-2021 */
		/* 53 */
		@NamedStoredProcedureQuery(name = "get_user_emergency_contactdetails_api", procedureName = "get_user_emergency_contactdetails_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		/* 07-09-2021 */
		/* 54 */
		@NamedStoredProcedureQuery(name = "get_user_emergency_contactnumber_api", procedureName = "get_user_emergency_contactnumber_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		/* 08-09-2021 */
		/* 37,48 No Changed */
		/* 55 */
		@NamedStoredProcedureQuery(name = "post_emergency_contact_api_data", procedureName = "post_emergency_contact_api_data", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "name", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "relation", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "platform", type = String.class) }),

		/* 56 */
		@NamedStoredProcedureQuery(name = "view_user_meddtls_byappno", procedureName = "view_user_meddtls_byappno", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type = String.class) }),

		/* 57 */
		@NamedStoredProcedureQuery(name = "get_time_slot_api", procedureName = "get_time_slot_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class) }),

		/* 13-09-2021 */
		/* 58 */
		@NamedStoredProcedureQuery(name = "health_provider_list", procedureName = "health_provider_list", parameters = {}),

		/* 14-09-2021 */
		/* 59 */
		@NamedStoredProcedureQuery(name = "find_health_provider_details", procedureName = "find_health_provider_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "longi", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "lati", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "addr", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "city", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "healthpro", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		/* 60 */
		@NamedStoredProcedureQuery(name = "update_emergency_contact_api_data", procedureName = "update_emergency_contact_api_data", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "name", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "relation", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "eid", type = String.class) }),

		/* 16-09-2021 */
		/* 61 */
		@NamedStoredProcedureQuery(name = "post_user_emergency_message", procedureName = "post_user_emergency_message", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "message", type = String.class) }),

		/* 22-09-2021 */
		/* 62 */
		@NamedStoredProcedureQuery(name = "delete_medicine_byappno", procedureName = "delete_medicine_byappno", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "srlone", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "srltwo", type = String.class) }),

		/* 23-09-2021 */
		/* 63 */
		@NamedStoredProcedureQuery(name = "pharmacy_list", procedureName = "pharmacy_list", parameters = {}),

		/* 64 */
		@NamedStoredProcedureQuery(name = "pharmacy_registration_mobile", procedureName = "pharmacy_registration_mobile", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "organizationid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "titleid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "docname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "experience", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "speciality", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "gender", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "address", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "cityid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pin", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mobno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "email", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "profileImage", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "role", type = String.class),
		/*
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "platform", type =
		 * String.class)
		 */ }),

		/* 65 */
		@NamedStoredProcedureQuery(name = "pharmacy_list_by_location", procedureName = "pharmacy_list_by_location", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "location", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "city", type = String.class) }),

		/* 66 */
		@NamedStoredProcedureQuery(name = "save_screen_test_report_data", procedureName = "save_screen_test_report_data", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "uniqueid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "name", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "aadhaar", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "gender", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "age", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "address", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "phc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "screentestdate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "createddate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testgroup", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testresult", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "unit", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromrange", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "torange", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "refrange", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class) }),

		/** 76 **/
		@NamedStoredProcedureQuery(name = "view_requested_medicine_details", procedureName = "view_requested_medicine_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "orderid", type = String.class) }),

		/** 76 **/
		@NamedStoredProcedureQuery(name = "save_biomed_implants_api_data", procedureName = "save_biomed_implants_api_data", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bioid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bioname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "biodate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bioreason", type = String.class) }),

		// @NamedStoredProcedureQuery(name = "get_user_appointment_list", procedureName
		// = "get_user_appointment_list", parameters = {
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type =
		// String.class) }),
		@NamedStoredProcedureQuery(name = "get_user_appointment_list", procedureName = "get_user_appointment_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class) }),

		/* 13-08-2021 */
		/* 38 */
		@NamedStoredProcedureQuery(name = "view_doctor_appointment_list", procedureName = "view_doctor_appointment_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class) }),
		/* 39 */
		@NamedStoredProcedureQuery(name = "changeUserAppointmentStatus", procedureName = "change_user_appointment_status", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appstatus", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "starturl", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "joinurl", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "responsebody", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_doctor_patient_email_list", procedureName = "get_doctor_patient_email_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appid", type = String.class) }),
		/* 40 */
		@NamedStoredProcedureQuery(name = "user_all_organization_list", procedureName = "user_all_organization_list", parameters = {}),
		/* 41 */
		// @NamedStoredProcedureQuery(name = "doctor_registration_mobile", procedureName
		// = "doctor_registration_mobile", parameters = {
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "organizationid",
		// type = String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "titleid", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "docname", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "educationid", type
		// = String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "speciality", type
		// = String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "dob", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "gender", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "address", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "countryid", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "bloodgroup", type
		// = String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "stateid", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "districtid", type
		// = String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "cityid", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "pin", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "homephone", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "officephone", type
		// = String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "mobno", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "email", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "alteremail", type
		// = String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "profileImage",
		// type = String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "role", type =
		// String.class) }),

		// Receptionist by priyanka
		@NamedStoredProcedureQuery(name = "reception_action_list", procedureName = "reception_action_list", parameters = {}),
		@NamedStoredProcedureQuery(name = "reception_dashboard_table", procedureName = "reception_dashboard_table", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class) }),
		@NamedStoredProcedureQuery(name = "reception_patient_details_by_id", procedureName = "reception_patient_details_by_id", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "reception_update_patient_details_by_id", procedureName = "reception_update_patient_details_by_id", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_status", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "note", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "opdid", type = String.class) }),

		/*
		 * @NamedStoredProcedureQuery(name = "reception_appointment_count",
		 * procedureName = "reception_appointment_count", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type =
		 * String.class) }),
		 * 
		 * @NamedStoredProcedureQuery(name = "reception_dashboard_patient_disease",
		 * procedureName = "reception_dashboard_patient_disease", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "receptionid", type
		 * = String.class) }),
		 * 
		 * @NamedStoredProcedureQuery(name = "reception_dashboard_appointment_status",
		 * procedureName = "reception_dashboard_appointment_status", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorid", type =
		 * String.class) }),
		 */
		@NamedStoredProcedureQuery(name = "doctor_registration_mobile", procedureName = "doctor_registration_mobile", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "organizationid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "titleid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "docname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "educationid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "speciality", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "gender", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "address", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bloodgroup", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "cityid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pin", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "homephone", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "officephone", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mobno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "email", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "alteremail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "profileImage", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "role", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "experience", type = String.class),
		}),

		@NamedStoredProcedureQuery(name = "doctor_registration_mobile_cbhi", procedureName = "doctor_registration_mobile_cbhi", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "organizationid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "titleid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "docname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "educationid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "speciality", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "gender", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "address", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bloodgroup", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "districtid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "cityid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pin", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "homephone", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "officephone", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mobno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "email", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "alteremail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "profileImage", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "role", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "experience", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "cb_staffid", type = String.class),
		}),
		
		/* 14-08-2021 */
		/* 42 */
		@NamedStoredProcedureQuery(name = "user_personal_information_list", procedureName = "user_personal_information_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		/* 43 */
		@NamedStoredProcedureQuery(name = "user_lab_test_report", procedureName = "user_lab_test_report", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		/* 44 */
		@NamedStoredProcedureQuery(name = "user_medication_details", procedureName = "user_medication_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		/* 45 */
		@NamedStoredProcedureQuery(name = "user_allergies_details", procedureName = "user_allergies_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		/* 46 */
		@NamedStoredProcedureQuery(name = "user_biomedical_details", procedureName = "user_biomedical_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		/* 47 */
		@NamedStoredProcedureQuery(name = "get_medicinelist_withtype", procedureName = "get_medicinelist_withtype", parameters = {}),
		/* 48 */
		// @NamedStoredProcedureQuery(name = "post_doctor_medication", procedureName =
		// "post_doctor_medication", parameters = {
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "casepaper", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "medid", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "noofdose", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "fromadate", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "todate", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "remarks", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "doctor", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "datamorn", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "datanoon", type =
		// String.class),
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "dataeven", type =
		// String.class) }),
		//

		@NamedStoredProcedureQuery(name = "post_doctor_medication", procedureName = "post_doctor_medication", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "medid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "noofdose", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "duration", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "remarks", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctor", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "datamorn", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "datanoon", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dataeven", type = String.class) }),

		/* 49 */
		@NamedStoredProcedureQuery(name = "user_appointment_screentest_list", procedureName = "user_appointment_screentest_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appointdate", type = String.class) }),
		/* 50 */
		@NamedStoredProcedureQuery(name = "user_appointment_checkup_list", procedureName = "user_appointment_checkup_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "appointdate", type = String.class) }),

		/* 18-08-2021 */
		/* 51 */
		@NamedStoredProcedureQuery(name = "user_vitalsign_details", procedureName = "user_vitalsign_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "other_users_profile", procedureName = "other_users_profile", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "update_vital_sign_details", procedureName = "update_vital_sign_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "subquery", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "casepaper", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "height", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "weight", type = String.class) }),

		@NamedStoredProcedureQuery(name = "post_pharmacy_request_byuser", procedureName = "post_pharmacy_request_byuser", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testsubquery", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),
		// REQUEST ADD lab
		@NamedStoredProcedureQuery(name = "patient_lab_request_add", procedureName = "patient_lab_request_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_values", type = String.class), }),
		/*
		 * 
		 * lab flow fro patient ---------- by Deepak
		 */
		@NamedStoredProcedureQuery(name = "patient_get_lab_list", procedureName = "patient_get_lab_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_place", type = String.class), }),

		@NamedStoredProcedureQuery(name = "lab_dashboard_view", procedureName = "lab_dashboard_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "reqdate", type = String.class), }),

		@NamedStoredProcedureQuery(name = "lab_dashboard_patient_modal", procedureName = "lab_dashboard_patient_modal", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "orderid", type = String.class) }),
		@NamedStoredProcedureQuery(name = "lab_save_lab_status", procedureName = "lab_save_lab_status", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_status", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_orderid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_checkboxval", type = String.class), }), // for
																														// Hie
																														// dashboard

		@NamedStoredProcedureQuery(name = "mys_dashboard_view_count", procedureName = "mys_dashboard_view_count", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// Diagnostic Lab
		@NamedStoredProcedureQuery(name = "mys_dashboard_view_diagnostic_lab", procedureName = "mys_dashboard_view_diagnostic_lab", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// Pathology Lab
		@NamedStoredProcedureQuery(name = "mys_dashboard_view_pathology_lab", procedureName = "mys_dashboard_view_pathology_lab", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// Total Pharmacy
		@NamedStoredProcedureQuery(name = "mys_dashboard_view_total_pharmacy", procedureName = "mys_dashboard_view_total_pharmacy", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// Ambulance
		@NamedStoredProcedureQuery(name = "mys_dashboard_view_ambulance", procedureName = "mys_dashboard_view_ambulance", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// Total Blood Bank
		@NamedStoredProcedureQuery(name = "mys_dashboard_view_blood_bank", procedureName = "mys_dashboard_view_blood_bank", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// Total Insurance Service Provider
		@NamedStoredProcedureQuery(name = "mys_dashboard_view_insurance", procedureName = "mys_dashboard_view_insurance", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// Gender Wise
		@NamedStoredProcedureQuery(name = "mys_dashboard_total_gender_wise", procedureName = "mys_dashboard_total_gender_wise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// Doctor Wise

		@NamedStoredProcedureQuery(name = "mys_dashboard_view_doctor_month_wise", procedureName = "mys_dashboard_view_doctor_month_wise", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),
		// pm by deepak eis hospital area wise dashboard
		@NamedStoredProcedureQuery(name = "mys_dashboard_view_hospital_area_wise", procedureName = "mys_dashboard_view_hospital_area_wise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),
		// pm by deepak eis clinic area wise dashboard
		@NamedStoredProcedureQuery(name = "mys_dashboard_view_clinic_area_wise", procedureName = "mys_dashboard_view_clinic_area_wise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "mys_dashboard_total_organ_donor", procedureName = "mys_dashboard_total_organ_donor", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "mys_dashboard_total_age_wise", procedureName = "mys_dashboard_total_age_wise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class) }),

		// get doctor account by deepak
		@NamedStoredProcedureQuery(name = "get_doctor_account", procedureName = "get_doctor_account", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctorId", type = String.class) }),
		// add consultant by doctor by deepak
		@NamedStoredProcedureQuery(name = "user_consultant_add_from_doctor", procedureName = "user_consultant_add_from_doctor", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_datefrom", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_doctor", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_type", type = String.class), }),
		// add guest register
		@NamedStoredProcedureQuery(name = "user_add_guest", procedureName = "user_add_guest", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "countryid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mobileno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "name", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regdno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "email", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "uhidno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "role", type = String.class), }),
		// Bpo Dashboard

		@NamedStoredProcedureQuery(name = "bpo_dashboard_get_idd", procedureName = "bpo_dashboard_get_idd", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "collectorid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "bpo_dashboard_checkup_status", procedureName = "bpo_dashboard_checkup_status", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class)
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type =
		// String.class)
		}),

		@NamedStoredProcedureQuery(name = "bpo_healthchkup_drilldown", procedureName = "bpo_healthchkup_drilldown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "bpo_healthchkup_aggrid", procedureName = "bpo_healthchkup_aggrid", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value1", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value2", type = String.class) }),
		// profile by deepak
		@NamedStoredProcedureQuery(name = "get_profileSwap_profiles", procedureName = "get_profileSwap_profiles", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class), }),

		@NamedStoredProcedureQuery(name = "chemist_save_medicine_status_out_delevery", procedureName = "chemist_save_medicine_status_out_delevery", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_status", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_orderid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_discount", type = String.class), }),
		// admin user by manmayee

		// MODIFY Admin User Status

		@NamedStoredProcedureQuery(name = "health_prevent_add", procedureName = "health_prevent_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_adminuser_view", procedureName = "patient_adminuser_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "reqdate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "admin_user_organization", procedureName = "admin_user_organization", parameters = {}),

		// admin user Edit by manmayee
		@NamedStoredProcedureQuery(name = "admin_user_organization_edit", procedureName = "admin_user_organization_edit", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_ords", type = String.class) }),

		// MODIFY Admin User Status

		@NamedStoredProcedureQuery(name = "adminUser_modify", procedureName = "adminUser_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_slNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_statuss", type = String.class),

		}),
		@NamedStoredProcedureQuery(name = "view_test_details_for_delivery_process", procedureName = "view_test_details_for_delivery_process", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_testid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_labid", type = String.class), }),
		@NamedStoredProcedureQuery(name = "view_patient_invoice_details", procedureName = "view_patient_invoice_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "uid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "oid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mdate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "view_patient_invoice_medicine_details", procedureName = "view_patient_invoice_medicine_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "uid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "oid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mdate", type = String.class) }),
		// pathologist approve test
		@NamedStoredProcedureQuery(name = "pathologist_approve_test", procedureName = "pathologist_approve_test", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testdate", type = String.class) }),
		@NamedStoredProcedureQuery(name = "save_wrizto_test_report_data", procedureName = "save_wrizto_test_report_data", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "regNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "screeningDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testResult", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "jsondata", type = String.class) }),

		@NamedStoredProcedureQuery(name = "save_nadi_test_report_datas", procedureName = "save_nadi_test_report_datasss", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_UHId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "jsondata", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pVata", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pPitta", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pKapha", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pDosha", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pPulse", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pRhytm", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pDscore", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pSscore", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_TSscore", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Bimunity", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Hscore", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_bala", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_agni", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Bdesc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Adesc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Laghu", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Guru", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_LGdesc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_kathina", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_murdu", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Mdesc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Sthula", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Sukshma", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_SSDesc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Tikshna", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Manda", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_BalaDesc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Snigdha", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Ruksha", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_SRDesc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_WPDesc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Thoughts", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_TDesc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Stress", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_SDesc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_Summary", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_CreatedDt", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_CreatedTm", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_VendorId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vikrutiVataScore", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vikrutiPittaScore", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vikrutiKaphaScore", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_appetite", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_digestion", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_positiveEmotions", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_negativeEmotions", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_activity", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_strength", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_attention", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_sleep", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_currentDosha", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_bodyImmunityDescr", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_digestionScoreDescr", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_hydrationScoreDescr", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_stressScoreDescr", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_grainsDos", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_grainsDonts", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_legumeDos", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_legumeDonts", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vegDos", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vegDonts", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_spicesDos", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_spicesDonts", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_leafyDos", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_leafyDonts", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_oilDos", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_oilDonts", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_nonvegDos", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_nonvegDonts", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fruitsDos", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fruitsDonts", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_nutsnDFDos", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_nutsnDFDonts", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_milkproductDos", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_milkproductDonts", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_recipeDos", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_recipeDonts", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_yogaDos", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_yogaDonts", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fitnessDos", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fitnessDonts", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_symptoms", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_prvata", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_prpitta", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_prkapha", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_jsondata", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_height", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_weight", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_bmi", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_age", type = String.class), }),

		@NamedStoredProcedureQuery(name = "get_nadi_details", procedureName = "get_nadi_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "crtDt", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_test_nadi_date", procedureName = "patient_test_nadi_date", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "piid", type = String.class) }),
//spiro

		@NamedStoredProcedureQuery(name = "save_spiro_test_report_datas", procedureName = "save_spiro_test_report_datas", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_uid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_docName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_docType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fileType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "createddt", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "createdtm", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "vendorid", type = String.class), }),

		@NamedStoredProcedureQuery(name = "save_spiro_test_report_data", procedureName = "save_spiro_test_report_data", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "sp_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "reg_no", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "height", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testtype", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "createdat", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "createddt", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testtime", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "active", type = Boolean.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "graphdetails", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "measurement", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "variancedetails", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "jsondata", type = String.class) }),

		// get spiro data

		@NamedStoredProcedureQuery(name = "get_spiro_details", procedureName = "get_spiro_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_spiro_details_list", procedureName = "get_spiro_details_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "check_mobile_number_exists", procedureName = "check_mobile_number_exists", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mobile", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_live_streaming_details_api", procedureName = "get_live_streaming_details_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "islive", type = String.class) }),

		// For Aditya Birla Insurance//

		@NamedStoredProcedureQuery(name = "get_patient_insurance_title_dropdown", procedureName = "get_patient_insurance_title_dropdown", parameters = {}),

		@NamedStoredProcedureQuery(name = "get_patient_insurance_maritalstatus_dropdown", procedureName = "get_patient_insurance_maritalstatus_dropdown", parameters = {}),

		@NamedStoredProcedureQuery(name = "get_patient_insurance_occupation_dropdown", procedureName = "get_patient_insurance_occupation_dropdown", parameters = {}),

		@NamedStoredProcedureQuery(name = "get_patient_insurance_relationcode_dropdown", procedureName = "get_patient_insurance_relationcode_dropdown", parameters = {}),

		// live stream
		// live stream
		@NamedStoredProcedureQuery(name = "live_streaming_add", procedureName = "live_streaming_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_livestreamId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lsName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lstype", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_liveStreamUrl", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lsStartDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lsEndDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lsStatus", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fromTime", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_toTime", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_contentType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_createdBy", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_active", type = String.class), }),

		@NamedStoredProcedureQuery(name = "live_streaming_view", procedureName = "live_streaming_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "live_streaming_edit", procedureName = "live_streaming_edit", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "id", type = String.class) }),

		@NamedStoredProcedureQuery(name = "live_streaming_modify", procedureName = "live_streaming_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_livestreamId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lsName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lstype", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_liveStreamUrl", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lsStartDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lsEndDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lsStatus", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fromTime", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_toTime", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_contentType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_createdBy", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_active", type = String.class), }),

		@NamedStoredProcedureQuery(name = "live_streaming_type_dropdown", procedureName = "live_streaming_type_dropdown", parameters = {}),

		@NamedStoredProcedureQuery(name = "pathology_lab_list", procedureName = "pathology_lab_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "patient_medicine_dosedetails", procedureName = "patient_medicine_dosedetails", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "mdate", type = String.class) }),

		// update height weight

		@NamedStoredProcedureQuery(name = "update_height_weight", procedureName = "update_height_weight", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_height", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_weight", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_age", type = String.class), }),

		// brscannnnn

		@NamedStoredProcedureQuery(name = "save_brscan_test_report_datas", procedureName = "save_brscan_test_report_datas", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_uid", type = String.class),
//							@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_docName", type = String.class),
//							@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_docType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fileType", type = String.class),
//							@StoredProcedureParameter(mode = ParameterMode.IN, name = "createddt", type = String.class),
//							@StoredProcedureParameter(mode = ParameterMode.IN, name = "createdtm", type = String.class),
//							@StoredProcedureParameter(mode = ParameterMode.IN, name = "vendorid", type = String.class), 
		}),

		@NamedStoredProcedureQuery(name = "get_brscan_details", procedureName = "get_brscan_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userid", type = String.class)

		}),

		// save_stethescope_test_report
		@NamedStoredProcedureQuery(name = "save_stethescope_test_report_datas", procedureName = "save_stethescope_test_report_datas", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_uid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stethscopereading", type = String.class) }),
		@NamedStoredProcedureQuery(name = "view_stethescopedatalist", procedureName = "view_stethescopedatalist", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "requestId", type = String.class) }),

		// ehsADMIN configuration equipment

		@NamedStoredProcedureQuery(name = "vle_list", procedureName = "vle_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "scheme_list", procedureName = "scheme_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "vleId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "package_list", procedureName = "package_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "schemeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "vleIds", type = String.class) }),

		@NamedStoredProcedureQuery(name = "equipment_test_list", procedureName = "equipment_test_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "packageId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "vleIds", type = String.class) }),

		@NamedStoredProcedureQuery(name = "vendor_list", procedureName = "vendor_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "equipment_add", procedureName = "equipment_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),

		@NamedStoredProcedureQuery(name = "equipment_configuration_list", procedureName = "equipment_configuration_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "vendor_wise_test_details", procedureName = "vendor_wise_test_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "packageId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "scheme_alacart_list", procedureName = "scheme_alacart_lists", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "vleIds", type = String.class) }),

		// vle
		@NamedStoredProcedureQuery(name = "vle_ledger_patient_list", procedureName = "vle_ledger_patient_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_enteredby", type = String.class) }),

		// ledger from data to data vle

		@NamedStoredProcedureQuery(name = "ledger_transaction_list_details", procedureName = "ledger_transaction_list_detailss", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = String.class), }),

		@NamedStoredProcedureQuery(name = "vle_dashboard_count_test_details", procedureName = "vle_dashboard_count_test_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "id", type = String.class) }),

		@NamedStoredProcedureQuery(name = "vle_scheme_amount_rechrage", procedureName = "vle_scheme_amount_rechrage", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "id", type = String.class) }),

		@NamedStoredProcedureQuery(name = "vle_recharge_add", procedureName = "vle_recharge_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_schemeAmt", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_cash", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_cardno", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_month", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_year", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_cvv", type = String.class) }),

		// vle profile

		@NamedStoredProcedureQuery(name = "vle_view_home_address", procedureName = "vle_view_home_address", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctOrId", type = String.class) }),

		// vle edit profile

		@NamedStoredProcedureQuery(name = "vle_edit_home_address", procedureName = "vle_edit_home_address", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctOrId", type = String.class) }),

		// modify vle profile

		@NamedStoredProcedureQuery(name = "vle_contact_details_modify", procedureName = "vle_contact_details_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_doctorId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_district", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_city", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_address", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_zipCode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_office", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_email", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_village", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_block", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_location", type = String.class), }),

		// vleadmin
		// vle scheme add
		@NamedStoredProcedureQuery(name = "vle_to_scheme_add", procedureName = "vle_to_scheme_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class), }),
		// Scheme to vle list
		@NamedStoredProcedureQuery(name = "vleadmin_scheme_to_vle_list", procedureName = "vleadmin_scheme_to_vle_list", parameters = {}),
		// vle header upload

		@NamedStoredProcedureQuery(name = "vleadmin_header_add", procedureName = "vleadmin_header_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vleId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_image", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_vle_header_list", procedureName = "user_vle_header_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "searchValue", type = String.class), }),

		@NamedStoredProcedureQuery(name = "vleadmin_ledger_list_vle", procedureName = "vleadmin_ledger_list_vles", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_enteredby", type = String.class), }),

		@NamedStoredProcedureQuery(name = "vleadmin_ledger_list", procedureName = "vleadmin_ledger_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_enteredby", type = String.class) }),
		// ledger from data to data vleadmin

		@NamedStoredProcedureQuery(name = "vleadmin_ledger_list_details", procedureName = "vleadmin_ledger_list_detailss", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class), }),

		@NamedStoredProcedureQuery(name = "view_user_interest_scheme_catagorylist", procedureName = "view_user_interest_scheme_catagorylist", parameters = {}),

		@NamedStoredProcedureQuery(name = "vle_scheme_amount", procedureName = "vle_scheme_amount", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "scheme_id", type = String.class) }),

		// vle equipment add

		@NamedStoredProcedureQuery(name = "vle_equipment_add", procedureName = "vle_equipment_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class) }),
		@NamedStoredProcedureQuery(name = "equipment_test_name_lists", procedureName = "equipment_test_name_lists", parameters = {}),
// vle equipment assign

		@NamedStoredProcedureQuery(name = "vleadmin_vle_assign_list", procedureName = "vleadmin_vle_assign_list", parameters = {}),
// equipment AssignedList
		@NamedStoredProcedureQuery(name = "vleadmin_equipment_assigned_list", procedureName = "vleadmin_equipment_assigned_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "vleadmin_vle_lists", procedureName = "vleadmin_vle_lists", parameters = {}),

// vle Approve

		@NamedStoredProcedureQuery(name = "vle_approve_update", procedureName = "vle_approve_update", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "vleId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class) }),

// update vle reject

		@NamedStoredProcedureQuery(name = "vle_reject_update", procedureName = "vle_reject_update", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "vleId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class) }),

//VLELAB
// patient lab test
		@NamedStoredProcedureQuery(name = "user_patient_test_view_details_vlelab", procedureName = "user_patient_test_view_details_vlelab", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "labid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pageno", type = Integer.class), }),

// get search patient vlelab
		@NamedStoredProcedureQuery(name = "user_patient_test_view_search_details_vlelab", procedureName = "user_patient_test_view_search_details_vlelab", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "labid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pageno", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_searchValue", type = String.class), }),

// Send sms
		@NamedStoredProcedureQuery(name = "lab_update_sms_status_vlelab", procedureName = "lab_update_sms_status_vlelab", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testdate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class) }),

// vle Booking Test Details //
		@NamedStoredProcedureQuery(name = "vle_regd_patient_list", procedureName = "vle_regd_patient_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_enteredby", type = String.class) }),

// lab booking package list
		@NamedStoredProcedureQuery(name = "lab_test_package_list", procedureName = "lab_test_package_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_enteredby", type = String.class) }),

		@NamedStoredProcedureQuery(name = "vle_booking_test_name_lists", procedureName = "vle_booking_test_name_listss", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class), }),
		@NamedStoredProcedureQuery(name = "lab_booking_test_add", procedureName = "lab_booking_test_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "packageList", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testList", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "labid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patid", type = String.class), }),

		@NamedStoredProcedureQuery(name = "lab_booking_package_add", procedureName = "lab_booking_package_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "packageList", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "labid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patid", type = String.class), }),

		@NamedStoredProcedureQuery(name = "lab_booking_package_test_add", procedureName = "lab_booking_package_test_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testList", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "labid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patid", type = String.class), }),

// lab packagewise test list

		@NamedStoredProcedureQuery(name = "lab_test_package_tests_list", procedureName = "lab_test_package_tests_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "idd", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pakId", type = String.class) }),
		@NamedStoredProcedureQuery(name = "vlelab_price", procedureName = "vlelab_price", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class) }),

//check testname exist
		@NamedStoredProcedureQuery(name = "check_testname_vlelab", procedureName = "check_testname_vlelab", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "packList", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testList", type = String.class) }),

		@NamedStoredProcedureQuery(name = "lab_edit_home_address", procedureName = "lab_edit_home_address", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctOrId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "lab_view_home_address", procedureName = "lab_view_home_address", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "doctOrId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "lab_contact_details_modify", procedureName = "lab_contact_details_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_doctorId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_district", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_city", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_address", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_zipCode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mobile", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_office", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_email", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_workLocation", type = String.class), }),

		/*
		 * @NamedStoredProcedureQuery(name = "user_state_list", procedureName =
		 * "user_state_list", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "country", type =
		 * Integer.class) }),
		 * 
		 * @NamedStoredProcedureQuery(name = "user_district_list", procedureName =
		 * "user_district_list", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "stateId", type =
		 * String.class) }),
		 * 
		 * @NamedStoredProcedureQuery(name = "user_city_list", procedureName =
		 * "user_city_list", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "districtId", type
		 * = String.class) }),
		 * 
		 * @NamedStoredProcedureQuery(name = "doctor_profile_document_upload_add",
		 * procedureName = "doctor_profile_document_upload_add", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_documentupload",
		 * type = String.class), }),
		 * 
		 * @NamedStoredProcedureQuery(name = "doctor_view_details", procedureName =
		 * "doctor_view_details", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "drid", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "roleid", type =
		 * String.class) }),
		 * 
		 * @NamedStoredProcedureQuery(name = "doctor_view_document_attachment",
		 * procedureName = "doctor_view_document_attachment", parameters = {
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "d_id", type =
		 * String.class),
		 * 
		 * @StoredProcedureParameter(mode = ParameterMode.IN, name = "r_id", type =
		 * String.class) }),
		 */

		@NamedStoredProcedureQuery(name = "stakeholder_add", procedureName = "stakeholder_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getStkholderName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getStkholderAdress", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getStkholderMobNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getStkholderDesignation", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getStkholderEmail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getPercentage", type = String.class) }),

		@NamedStoredProcedureQuery(name = "stakeholder_modify", procedureName = "stakeholder_modify", parameters = {

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_stakeholderId", type = String.class),

				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getStkholderName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getStkholderAdress", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getStkholderMobNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getStkholderDesignation", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getStkholderEmail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getPercentage", type = String.class) }),

		@NamedStoredProcedureQuery(name = "stakeholder_list", procedureName = "stakeholder_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "stakeholder_edit", procedureName = "stakeholder_edit", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_stakeholderId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "scheme_add", procedureName = "scheme_adds", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_schemeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_schemeName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_schemeType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_status", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_minDeposit", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_minBalance", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_percentageWarning", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_maximumdiscount", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stakeholderlist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testList", type = String.class) }),

		// modify
		@NamedStoredProcedureQuery(name = "scheme_modify", procedureName = "scheme_modifys", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_schemeId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_schemeName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_schemeType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_status", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_minDeposit", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_minBalance", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_percentageWarning", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_maximumdiscount", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "stakeholderlist", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "testList", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "packageList", type = String.class) }),

		@NamedStoredProcedureQuery(name = "vle_package_add", procedureName = "vle_package_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getTestName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getPackagePrice", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getTestDiscount", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getLabId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "vleadmin_packagelist_view", procedureName = "vleadmin_packagelist_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "selectedRowsString", type = String.class) }),

		@NamedStoredProcedureQuery(name = "package_add_for_scheme", procedureName = "package_add_for_scheme", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "value", type = String.class), }),

		@NamedStoredProcedureQuery(name = "vleadmin_select_test_view", procedureName = "vleadmin_select_test_view", parameters = {}),

		@NamedStoredProcedureQuery(name = "scheme_view", procedureName = "scheme_view", parameters = {}),

		@NamedStoredProcedureQuery(name = "scheme_details_edit", procedureName = "scheme_details_edits", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_ords", type = String.class) }),

		@NamedStoredProcedureQuery(name = "scheme_test_edit_list", procedureName = "scheme_test_edit_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "selectedRowsString", type = String.class) }),

		@NamedStoredProcedureQuery(name = "scheme_stakeholder_edit_list", procedureName = "scheme_stakeholder_edit_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "selectedRowsString", type = String.class) }),

		@NamedStoredProcedureQuery(name = "scheme_test_after_package", procedureName = "scheme_test_after_package", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pckgId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_test_name_list_scheme", procedureName = "user_test_name_list_scheme", parameters = {}),

		@NamedStoredProcedureQuery(name = "vle_test_name_lists", procedureName = "vle_test_name_lists", parameters = {}),

		@NamedStoredProcedureQuery(name = "vle_test_add", procedureName = "vle_test_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_grpname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_testname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_tsestprc", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_type", type = String.class) }),

		@NamedStoredProcedureQuery(name = "user_scheme_list", procedureName = "user_scheme_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "scheme_test_list_view", procedureName = "scheme_test_list_view", parameters = {}),

		@NamedStoredProcedureQuery(name = "vlelab_ledger_patient_list", procedureName = "vlelab_ledger_patient_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_enteredby", type = String.class) }),

		@NamedStoredProcedureQuery(name = "ledger_transaction_ledger_vlelab", procedureName = "ledger_transaction_ledger_vlelabs", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "fromDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "toDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "userId", type = String.class), }),

		@NamedStoredProcedureQuery(name = "vle_patient_booking_list", procedureName = "vle_patient_booking_lists", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_enteredby", type = String.class) }),

		@NamedStoredProcedureQuery(name = "vle_booking_all_test_details", procedureName = "vle_booking_all_test_detailss", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "idd", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pakId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_details_billing", procedureName = "patient_details_billing", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bookingId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bookingDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_billing_test_list_packageWise", procedureName = "patient_billing_test_list_packageWise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bookingId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bookingDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_billing_test_details_testwise", procedureName = "patient_billing_test_details_testwise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bookingId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bookingDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_billing_test_price_packagewise", procedureName = "patient_billing_test_price_packagewise", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bookingId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bookingDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_billing_total_amount", procedureName = "patient_billing_total_amount", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bookingId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bookingDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "patient_billing_grand_total_amount", procedureName = "patient_billing_grand_total_amount", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patientId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bookingId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bookingDate", type = String.class) }),

		@NamedStoredProcedureQuery(name = "vle_lab_speciality_list", procedureName = "vle_lab_speciality_list", parameters = {}),

		@NamedStoredProcedureQuery(name = "debit_price_add", procedureName = "debit_price_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_totalPrice", type = String.class), }),

		@NamedStoredProcedureQuery(name = "bill_discount_price_add", procedureName = "bill_discount_price_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_bookingId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_billingdiscount", type = String.class), }),
		// vLE API
		@NamedStoredProcedureQuery(name = "view_vlevendelist", procedureName = "view_vlevendelist", parameters = {}),

		@NamedStoredProcedureQuery(name = "view_vlevender_testlist", procedureName = "view_vlevender_testlists", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "bookingId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "time", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "vendorId", type = String.class) }),

		@NamedStoredProcedureQuery(name = "lab_regd_patient_list", procedureName = "lab_regd_patient_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_enteredby", type = String.class) }),

		@NamedStoredProcedureQuery(name = "vlelab_medtel_test_name", procedureName = "vlelab_medtel_test_name", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "datee", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "timee", type = String.class) }),

		@NamedStoredProcedureQuery(name = "get_vlelab_date_time_lists", procedureName = "get_vlelab_date_time_lists", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "datee", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "idd", type = String.class), }),

		@NamedStoredProcedureQuery(name = "post_testname_document_dataupload_api", procedureName = "post_testname_document_dataupload_api", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dataUploaddetails", type = String.class) }),

		// api for vlelab health screening
		@NamedStoredProcedureQuery(name = "get_vlelab_appointmentlist_apiscrntestdata", procedureName = "get_vlelab_appointmentlist_apiscrntestdata", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "labid", type = String.class) }),

		// birla status add

		@NamedStoredProcedureQuery(name = "birla_status_add", procedureName = "birla_status_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_time", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_testname", type = String.class), }),

		@NamedStoredProcedureQuery(name = "user_add_vle_registrations", procedureName = "user_add_vle_registrations", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_profileImg", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_hsId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_name", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_exp", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_role", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_speciality", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_jobType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_gender", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_address", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dist", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_city", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pin", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_village", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_block", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_location", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_file", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fileName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_billamt", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_cash", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_cardNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_cardHolderName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_transactionRefNo", type = String.class),
				// @StoredProcedureParameter(mode = ParameterMode.IN, name = "p_cvv", type =
				// String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "interestlist", type = String.class) }),

		// vle thru lab regd

		@NamedStoredProcedureQuery(name = "user_add_lab_prof_registration", procedureName = "user_add_lab_prof_registration", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_profileImg", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_hsId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_name", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_password", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_exp", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_role", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_speciality", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_jobType", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_gender", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_address", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_country", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_dist", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_city", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_pin", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mob", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_mail", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_village", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_block", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_location", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_file", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_fileName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_createdBy", type = String.class) }),

		@NamedStoredProcedureQuery(name = "save_stress_test_report_datas", procedureName = "save_stress_test_report_datas", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_uid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_file", type = String.class), }),

		@NamedStoredProcedureQuery(name = "get_stress_details", procedureName = "get_stress_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_userid", type = String.class)

		}),

		@NamedStoredProcedureQuery(name = "get_stress_details_view", procedureName = "get_stress_details_view", parameters = {}),

		@NamedStoredProcedureQuery(name = "user_getabhaCard_details", procedureName = "user_getabhaCard_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "patid", type = String.class) }),

		@NamedStoredProcedureQuery(name = "projectdetails_add", procedureName = "projectForpackageNTest_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getProjectId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getProjectName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getGroupId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getVleId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getPackagePrice", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getEGname", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_getTestName", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_type", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_testPrice", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_schemeId", type = String.class)

		}),

		@NamedStoredProcedureQuery(name = "get_getPackageAndTestList_dropdown", procedureName = "get_getPackageAndTestList_dropdown", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "projectId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "searchValue", type = String.class) }),

		@NamedStoredProcedureQuery(name = "add_insurance_Details", procedureName = "add_insurance_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patientId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_policyNo", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_policyStartDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_policyEndDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_coiNumber", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_requestId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_jsonData", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_policyOrigin", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_sum_insured", type = String.class), }),

		// health_tips
		@NamedStoredProcedureQuery(name = "health_tips_add", procedureName = "health_tips_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_healthtipId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_descr", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_startdate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_enddate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_attachment", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_createdBy", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lang", type = String.class), }),

		@NamedStoredProcedureQuery(name = "health_tips_view", procedureName = "health_tips_view", parameters = {
		// @StoredProcedureParameter(mode = ParameterMode.IN, name = "userid", type =
		// String.class)
		}),

		@NamedStoredProcedureQuery(name = "health_tips_edit", procedureName = "health_tips_edit", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "id", type = String.class) }),

		@NamedStoredProcedureQuery(name = "health_tips_modify", procedureName = "health_tips_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_healthtipId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_descr", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_startDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_endDate", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_attachment", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_createdBy", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lang", type = String.class), }),

		@NamedStoredProcedureQuery(name = "health_tips_lang_view", procedureName = "health_tips_lang_view", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_lang", type = String.class) }),

		// medpedia vieww
		@NamedStoredProcedureQuery(name = "medpedia_data_view", procedureName = "medpedia_data_view", parameters = {}),

		// package_test_view_json vieww
		@NamedStoredProcedureQuery(name = "package_test_view_json", procedureName = "package_test_view_json", parameters = {}),

		// package_test_view_json vieww
		@NamedStoredProcedureQuery(name = "doctor_information_list", procedureName = "doctor_information_list", parameters = {}),

		/// my album procedureeee
		// add
//		@NamedStoredProcedureQuery(name = "add_My_Album_Data", procedureName = "add_My_Album_Data", parameters = {
//				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class),
//				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_descr", type = String.class),
//				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_attachment", type = String.class),
//				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_createdBy", type = String.class), }),
		// view
//		@NamedStoredProcedureQuery(name = "view_My_Album_Data", procedureName = "view_My_Album_Data", parameters = {}),

		// view stemcell data
		@NamedStoredProcedureQuery(name = "view_stemcell_data", procedureName = "view_stemcell_data", parameters = {}),
		// view new govt schemes data
		@NamedStoredProcedureQuery(name = "view_govt_scheme_new", procedureName = "view_govt_scheme_new", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class), }),
		// view new govt schemes data
		@NamedStoredProcedureQuery(name = "govt_scheme_type_new", procedureName = "govt_scheme_type_new", parameters = {}),

		// view view_health_days data search by date
		@NamedStoredProcedureQuery(name = "healthdays_data_view", procedureName = "healthdays_data_view", parameters = {}),

		// view view_fitness_vedio_data data
		@NamedStoredProcedureQuery(name = "view_fitness_vedio_data", procedureName = "view_fitness_vedio_data", parameters = {}),
		// add
		@NamedStoredProcedureQuery(name = "fitness_vedio_add", procedureName = "fitness_vedio_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vedio", type = String.class), }),
		// modifry
		@NamedStoredProcedureQuery(name = "fitness_vedio_modify", procedureName = "fitness_vedio_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_vedio", type = String.class), }),
		// edit
		@NamedStoredProcedureQuery(name = "fitness_vedio_edit", procedureName = "fitness_vedio_edit", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class), }),
		// view_medipedia_pdf data
		@NamedStoredProcedureQuery(name = "view_medipedia_pdf", procedureName = "view_medipedia_pdf", parameters = {}),
		// view view_health_days data search by date
		@NamedStoredProcedureQuery(name = "healthdays_daysview", procedureName = "healthdays_daysview", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dateid", type = String.class), }),
		// view job course data
		@NamedStoredProcedureQuery(name = "job_course_data_view", procedureName = "job_course_data_view", parameters = {}),
		// view govt course data
		@NamedStoredProcedureQuery(name = "govt_course_data_view", procedureName = "govt_course_data_view", parameters = {}),
		// view event data
		@NamedStoredProcedureQuery(name = "events_data_view", procedureName = "events_data_view", parameters = {}),
		// view view_health_days data search by date
		@NamedStoredProcedureQuery(name = "insurance_view_by_id", procedureName = "insurance_view_by_id", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patid", type = String.class), }),
		// view Regd details api
		@NamedStoredProcedureQuery(name = "get_registration_details", procedureName = "get_registration_details", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "user_id", type = String.class), }),

		// add health days
		@NamedStoredProcedureQuery(name = "health_days_add", procedureName = "health_days_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_descr", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_attachment", type = String.class), }),

		// edit healthdays
		@NamedStoredProcedureQuery(name = "health_days_edit", procedureName = "health_days_edit", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "id", type = String.class), }),
		// modify health days
		@NamedStoredProcedureQuery(name = "health_days_modify", procedureName = "health_days_modify", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_hpId", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_descr", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_attachment", type = String.class), }),

		@NamedStoredProcedureQuery(name = "govt_schemes_add", procedureName = "govt_schemes_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_govt_scheme_type", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_icon", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_created_by", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_flag", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_govtscheme_id", type = Integer.class), }),
		@NamedStoredProcedureQuery(name = "govt_schemes_details_add", procedureName = "govt_schemes_details_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_govtscheme_id", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_title", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_content", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_image", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_created_by", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_flag", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_schemedtls_id", type = Integer.class), }),
		@NamedStoredProcedureQuery(name = "get_govt_scheme_list", procedureName = "get_govt_scheme_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_scheme_id", type = Integer.class), }),
		@NamedStoredProcedureQuery(name = "get_govt_schemedetls_list", procedureName = "get_govt_schemedetls_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_scheme_id", type = Integer.class), }),
		@NamedStoredProcedureQuery(name = "fn_stemcell_add", procedureName = "fn_stemcell_add", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_stemcellId", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_stemcelltitle", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_stemcellcontent", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_stemcellimg", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_flag", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_createdBy", type = String.class), }),
		@NamedStoredProcedureQuery(name = "get_govt_scheme_stem_cell", procedureName = "get_govt_scheme_stem_cell", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_type", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_govt_type", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = Integer.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_state_id", type = Integer.class), }),
		@NamedStoredProcedureQuery(name = "get_stem_list", procedureName = "get_stem_list", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_stemcellId", type = Integer.class), }),
		@NamedStoredProcedureQuery(name = "get_screening_test_report_digitally", procedureName = "get_screening_test_report_digitally", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patient_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_screening_date", type = String.class), }),
		//My Album
		
		//add
		@NamedStoredProcedureQuery(name = "add_My_Album_Data", procedureName = "add_My_Album_Data", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "dataUploaddetails", type = String.class), }),
		// view
		@NamedStoredProcedureQuery(name = "view_My_Album_Data", procedureName = "view_My_Album_Data", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_type", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_id", type = String.class), }),
		// view type list
		@NamedStoredProcedureQuery(name = "myalbum_type_list", procedureName = "myalbum_type_list", parameters = {}),
		
		//insuranse term details
		
		@NamedStoredProcedureQuery(name = "get_all_insuranse_term_view", procedureName = "get_all_insuranse_term_view", parameters = {}),
		
		@NamedStoredProcedureQuery(name = "wp_add_manual_test_data", procedureName = "wp_add_manual_test_data", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patient_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_screening_date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_screening_time", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_test_group", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_test_name", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_test_value", type = Double.class), 
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_flag", type = String.class), }),
		
		@NamedStoredProcedureQuery(name = "get_test_data_set", procedureName = "get_test_data_set", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patient_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_screening_from_date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_screening_to_date", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_test_group", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_test_name", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_data_for", type = String.class), }),
		
		@NamedStoredProcedureQuery(name = "get_test_list_for_health_chart", procedureName = "get_test_list_for_health_chart", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_patient_id", type = String.class), }),
		
		@NamedStoredProcedureQuery(name = "get_user_det_for_access_token", procedureName = "get_user_det_for_access_token", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "p_username", type = String.class), }),
		
/*Payment Regd*/
		
		@NamedStoredProcedureQuery(name = "save_payment_details_registration", procedureName = "save_payment_details_registration", parameters = {
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "order_id", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "razor_ordrid", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "statuss", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "amount", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "type", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "payment_mode", type = String.class),
				@StoredProcedureParameter(mode = ParameterMode.IN, name = "payment_for", type = String.class) }),
		
		// payment status update
				@NamedStoredProcedureQuery(name = "save_payment_registration_status", procedureName = "save_payment_registration_statusP", parameters = {
						@StoredProcedureParameter(mode = ParameterMode.IN, name = "razor_ordrid", type = String.class),
						@StoredProcedureParameter(mode = ParameterMode.IN, name = "razor_payid", type = String.class),
						@StoredProcedureParameter(mode = ParameterMode.IN, name = "status", type = String.class)}),

		

})

/**
 * @author NirmalyaLabs
 *
 */
public class BaseEntityClass {

	@Id
	private Integer pKey;

	public BaseEntityClass() {
		super();
	}

	public Integer getpKey() {
		return pKey;
	}

	public void setpKey(Integer pKey) {
		this.pKey = pKey;
	}

	/**
	 * Overrides toString method for converting class to string and back
	 **/
	@Override
	public String toString() {
		ObjectMapper mapperObj = new ObjectMapper();
		String jsonStr;
		try {
			jsonStr = mapperObj.writeValueAsString(this);
		} catch (IOException ex) {

			jsonStr = ex.toString();
		}
		return jsonStr;
	}
}
