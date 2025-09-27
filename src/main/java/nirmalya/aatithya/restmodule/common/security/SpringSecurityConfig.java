package nirmalya.aatithya.restmodule.common.security;

import java.util.Arrays;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import nirmalya.aatithya.restmodule.security.config.JwtAuthenticationEntryPoint;
import nirmalya.aatithya.restmodule.security.config.JwtRequestFilter;

/**
 * @author Jinesh
 *
 */
@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
@CrossOrigin(origins = "*")
public class SpringSecurityConfig extends WebSecurityConfigurerAdapter {

	@Autowired
	private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

	@Autowired
	private UserDetailsService jwtUserDetailsService;

	@Autowired
	private JwtRequestFilter jwtRequestFilter;

	@Autowired
	public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
		// configure AuthenticationManager so that it knows from where to load
		// user for matching credentials
		// Use BCryptPasswordEncoder
		auth.userDetailsService(jwtUserDetailsService).passwordEncoder(passwordEncoder());
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	@Override
	public AuthenticationManager authenticationManagerBean() throws Exception {
		return super.authenticationManagerBean();
	}

	@Bean
	public CorsFilter corsFilter() {
		final UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		final CorsConfiguration configuration = new CorsConfiguration();
		configuration.setAllowCredentials(true);
		configuration.setAllowedOrigins(Collections.singletonList("*"));
		configuration.setAllowedHeaders(Collections.singletonList("*"));
		configuration.setAllowedMethods(Collections.singletonList("*"));
		source.registerCorsConfiguration("/**", configuration);
		return new CorsFilter(source);
	}

	@Override
	protected void configure(HttpSecurity httpSecurity) throws Exception {
		// We don't need CSRF for this example
		httpSecurity.csrf().disable();
		httpSecurity.cors().and()
				// dont authenticate this particular request
				.authorizeRequests()
				// .antMatchers("/**").permitAll()
				.antMatchers("/authenticate").permitAll().antMatchers("/document/**").permitAll()
				.antMatchers("/user/**").permitAll().antMatchers("/doctor/**").permitAll().antMatchers("/lab/**")
				.permitAll().antMatchers("/reception/**").permitAll().antMatchers("/chemist/**").permitAll()
				.antMatchers("/ambulance/**").permitAll().antMatchers("/bloodbank/**").permitAll().antMatchers("/pm/**")
				.permitAll().antMatchers("/bpo/**").permitAll().antMatchers("/syndicate/**").permitAll()
				.antMatchers("/dropdown/get-country-lists").permitAll().antMatchers("/adminorganization/**").permitAll()
				.antMatchers("/pathologist/**").permitAll().antMatchers("/vle/**").permitAll()
				.antMatchers("/vleadmin/**").permitAll().antMatchers("/ehsadmin/**").permitAll()
				.antMatchers("/vlelab/**").permitAll().antMatchers("/vlesuperadmin/**").permitAll()
				.antMatchers("/cbhi/api/access-token").permitAll()
				/*
				 * .antMatchers("/api/login").permitAll()
				 * .antMatchers("/api/get-user-title-list").permitAll()
				 * .antMatchers("/api/get-gender-list").permitAll()
				 * .antMatchers("/api/get-country-list").permitAll()
				 * .antMatchers("/api/get-district-list").permitAll()
				 * .antMatchers("/api/get-city-list").permitAll()
				 * .antMatchers("/api/get-hospital-list").permitAll()
				 * .antMatchers("/api/get-bloodgroup-list").permitAll()
				 * .antMatchers("/api/get-speciality-list").permitAll()
				 * .antMatchers("/api/get-relation-list").permitAll()
				 * .antMatchers("/api/get-state-list").permitAll()
				 * .antMatchers("/api/get-hospital-list").permitAll()
				 * .antMatchers("/api/get-doctor-list").permitAll()
				 * .antMatchers("/api/get-all-organization-list").permitAll()
				 * .antMatchers("/api/medtel-screening-test-report").permitAll()
				 * .antMatchers("/api/user-self-registration").permitAll()
				 * .antMatchers("/api/doctor-registration-details").permitAll()
				 * .antMatchers("/api/get-medicine-list-with-type").permitAll()
				 * .antMatchers("/swagger-ui.html").permitAll()
				 */
//				
//				.antMatchers("/api/post-doctor-appointment").permitAll()
//				.antMatchers("/api/view-doctor-appointment-list").permitAll()
//				.antMatchers("/api/change-user-appointment-status").permitAll()
//				.antMatchers("/api/get-user-appointment-list").permitAll()
//				.antMatchers("/api/post-thyrocare-order-details").permitAll()
//				.antMatchers("/api/get-user-thyroOrderlist-list").permitAll()
//				

				.antMatchers("/api/login").permitAll().antMatchers("/api/get-user-title-list").permitAll()
				.antMatchers("/api/get-gender-list").permitAll().antMatchers("/api/get-country-list").permitAll()
				.antMatchers("/api/get-district-list").permitAll().antMatchers("/api/get-city-list").permitAll()
				.antMatchers("/api/get-hospital-list").permitAll().antMatchers("/api/get-bloodgroup-list").permitAll()
				.antMatchers("/api/get-speciality-list").permitAll().antMatchers("/api/get-health-provider-list")
				.permitAll().antMatchers("/api/get-relation-list").permitAll().antMatchers("/api/get-state-list")
				.permitAll().antMatchers("/api/get-hospital-list").permitAll().antMatchers("/api/get-doctor-list")
				.permitAll().antMatchers("/api/get-pharmacy-list").permitAll()
				.antMatchers("/api/get-all-organization-list").permitAll()
				.antMatchers("/api/medtel-screening-test-report").permitAll()
				.antMatchers("/api/manual-screening-test-report").permitAll().antMatchers("/api/user-self-registration")
				.permitAll().antMatchers("/api/doctor-registration-details").permitAll()
				.antMatchers("/api/get-medicine-list-with-type").permitAll()
				.antMatchers("/api/post-user-medication-doctor").permitAll()
				.antMatchers("/api/post-pharmacy-registration").permitAll()
				.antMatchers("/api/get-pharmacy-list-by-location").permitAll()
				.antMatchers("/api/save-screen-test-report").permitAll()
				.antMatchers("/api/system-screening-test-report").permitAll().antMatchers("/swagger-ui.html")
				.permitAll().antMatchers("/api/view-package-test-view-json").permitAll()
				.antMatchers("/api/rest-get-health-days-data").permitAll()
				.antMatchers("/api/get-doctor-speciality-list").permitAll().antMatchers("/api/get-pharmacy-org-list")
				.permitAll().antMatchers("/api/get-ambulance-org-list").permitAll()
				.antMatchers("/api/get-bloodbank-org-list").permitAll().antMatchers("/api/get-ngo-org-list").permitAll()

				.antMatchers("/api/get-adm-equipment-list").permitAll().antMatchers("/api/get-allergy-name-list")
				.permitAll().antMatchers("/api/get-allergy-type-list").permitAll()

				// 02-10-2021
				.antMatchers("/api/geo-user-registration").permitAll().antMatchers("/api/geo-post-doctor-appointment")
				.permitAll().antMatchers("/api/geo-update-user-appointment-status").permitAll()
				.antMatchers("/api/geo-post-user-medication-doctor").permitAll()
				.antMatchers("/api/geo-post-user-test-by-doctor").permitAll()
				.antMatchers("/api/geo-post-user-pharmacy-request").permitAll()

				.antMatchers("/api/view-user-medicine-details-by-appno").permitAll()
				.antMatchers("/api/view-user-test-details-by-appno").permitAll().antMatchers("/api/login-with-otp")
				.permitAll().antMatchers("/api/get-lab-list-by-location").permitAll()
				.antMatchers("/api/get-testname-list").permitAll()

				.antMatchers("/api/get-organ-list").permitAll().antMatchers("/api/get-tissue-list").permitAll()

				.antMatchers("/api/forgot-password-get-otp").permitAll().antMatchers("/api/change-password").permitAll()

				.antMatchers("/api/forgot-userid-get-otp").permitAll().antMatchers("/api/forgot-userid-send-sms")
				.permitAll().antMatchers("/api/get-otp-emergency-access").permitAll()
				.antMatchers("/api/get-ambulance-actionlist").permitAll().antMatchers("/api/get-ambulance-orglist")
				.permitAll().antMatchers("/api/get-bloodbank-orglist").permitAll()
				.antMatchers("/api/get-immunization-type-list").permitAll()

				.antMatchers("/api/get-document-type-list").permitAll().antMatchers("/api/post-medical-dataupload-api")
				.permitAll()

				.antMatchers("/api/get-smoking-details-list").permitAll().antMatchers("/api/get-alchohol-details-api")
				.permitAll()

				.antMatchers("/api/get-patients-testdetails").permitAll().antMatchers("/api/get-disease-info-list")
				.permitAll().antMatchers("/api/ukd-system-screening-test-report").permitAll()

				.antMatchers("/api/get-pharmacy-list-by-searchvalue").permitAll()
				.antMatchers("/api/get-lab-list-by-searchvalue").permitAll()
				.antMatchers("/api/get-doctorreceptionist-list").permitAll().antMatchers("/api/get-doctor-list-by-org")
				.permitAll().antMatchers("/api/get-phc-list-by-id").permitAll()
				.antMatchers("/api/view-government-scheme-list").permitAll()
				.antMatchers("/api/view-medicine-priceby-organization").permitAll()
				.antMatchers("/api/doctor-opd-weekly").permitAll().antMatchers("/api/post-add-organization-api")
				.permitAll()

				.antMatchers("/api/signup-by-pathologist-abhaid").permitAll()

				.antMatchers("/api/login-multiple-user").permitAll().antMatchers("/api/login-multiple-user-with-otp")
				.permitAll().antMatchers("/api/get-role-api").permitAll()
				.antMatchers("/api/get-syndicate-partner-organization").permitAll()
				.antMatchers("/api/view-test-priceby-organization").permitAll()
				.antMatchers("/api/post-data-for-news-media").permitAll().antMatchers("/api/get-news-media-details-api")
				.permitAll().antMatchers("/api/get-patient-details-throughid").permitAll()
				.antMatchers("/api/post-data-for-news-media-web").permitAll().antMatchers("/api/get-version")
				.permitAll().antMatchers("/api/nasan-system-screening-test-report").permitAll()
				// Aditya birla //
				.antMatchers("/api/get-insurance-title-list").permitAll()
				.antMatchers("/api/get-insurance-relationCode-list").permitAll()
				.antMatchers("/api/get-insurance-maritalstatus-list").permitAll()
				.antMatchers("/api/get-insurance-ocupation-list").permitAll()
				.antMatchers("/api/get-Insurance-Pincode-Autosearch").permitAll()
				.antMatchers("/api/register-insurance-adityabirla").permitAll()
				.antMatchers("/api/post-test-report-wrizto").permitAll().antMatchers("/api/register-paymentgateway")
				.permitAll().antMatchers("/api/post-test-report-spiro").permitAll()
				.antMatchers("/api/get-patient-aadhaar-exists").permitAll()

				.antMatchers("/api/get-insuranceAditya-patient-details").permitAll()
				.antMatchers("/api/post-ecg-test-report-nasan").permitAll().antMatchers("/api/post-test-report-nasan")
				.permitAll().antMatchers("/api/post-activity-log-api").permitAll()
				.antMatchers("/api/get-news-media-details-api").permitAll()
				.antMatchers("/api/delete-news-media-details-api").permitAll().antMatchers("/api/get-pet-list")
				.permitAll().antMatchers("/api/get-otp-for-username").permitAll()
				.antMatchers("/api/post-update-username").permitAll().antMatchers("/api/get-mother-count-list")
				.permitAll().antMatchers("/api/get-patient-aadhaar-exists").permitAll()
				.antMatchers("/api/post-test-report-wrizto").permitAll()

				.antMatchers("/api/post-test-report-nadi").permitAll().antMatchers("/api/post-test-report-spiro")
				.permitAll().antMatchers("/user/rest-getSpiroTetailss").permitAll()

				.antMatchers("/api/get-live-streaming-details-api").permitAll()
				.antMatchers("/api/post-updateheightweight/**").permitAll()
				.antMatchers("/api/post-test-report-sthescope").permitAll()
				.antMatchers("/api/rest-getTestReportSthescope").permitAll()
				.antMatchers("/api/view-vle-vender-testlist").permitAll()

				.antMatchers("/api/rest-getAllLabRegdListView").permitAll()

				.antMatchers("/api/rest-getAllLabMedtelTests").permitAll()

				.antMatchers("/api/rest-getAllvlelabDateTimeLists").permitAll()

				.antMatchers("/api/post-testname-document-upload").permitAll()

				.antMatchers("/api/view-vlelabAppointmentlist").permitAll()

				.antMatchers("/user/rest-getTestNadi/**").permitAll().antMatchers("/api/rest-addstatusbirla/**")
				.permitAll()

				.antMatchers("/api/rest-getStressQuantifier").permitAll()
				.antMatchers("/vlesuperadmin/get-PackageAndTest-list").permitAll()
				.antMatchers("/api/rest-getStressQuantifierView").permitAll().antMatchers("/api/authourize").permitAll()
				.antMatchers("/user/rest-addInsurancesDetails").permitAll()
				.antMatchers("/user/rest-viewCurrentPrescription").permitAll()
				.antMatchers("/user/rest-viewCurrentPrescriptionMedList").permitAll()
				.antMatchers("/user/rest-viewCurrentPrescriptionTestList").permitAll()
				.antMatchers("/user/add-aditya-birla-ins-response").permitAll()
				.antMatchers("/api/update-user-thyroCancel-List").permitAll()
				.antMatchers("/api/doctor-personal-information-list").permitAll()

				// myAlbum
				.antMatchers("/user/rest-addMyAlbumData").permitAll().antMatchers("/user/rest-getMyAlbumData")
				.permitAll().antMatchers("/api/stemcell-data-view").permitAll()
				.antMatchers("/api/view-new-govt-schemes").permitAll().antMatchers("/api/health-days-data-view")
				.permitAll().antMatchers("/api/view-fitness-vedio-data").permitAll()
				.antMatchers("/user/rest-getHealthTipsDataFilterLang").permitAll()
				.antMatchers("/api/govt-scheme-type-dropdown").permitAll().antMatchers("/api/view-medipedia-pdf-data")
				.permitAll().antMatchers("/api/rest-get-healthdaydataBydate").permitAll()
				.antMatchers("/api/rest-getJobCourses").permitAll().antMatchers("/api/rest-getGovtCourses").permitAll()
				.antMatchers("/api/rest-getEventData").permitAll().antMatchers("/user/view-aditya-birla-ins-response")
				.permitAll().antMatchers("/api/get-all-speciality-list").permitAll()
				.antMatchers("/api/get-all-regd-list").permitAll().antMatchers("/api/rest-addHealthDays").permitAll()
				.antMatchers("/api/rest-editHealthDaysData").permitAll().antMatchers("/api/myalbum-type-dropdown")
				.permitAll().antMatchers("/api/getInsuranceTermDetails").permitAll()
				.antMatchers("/api/save-payment-details-web-regd").permitAll()
				.antMatchers("/api/rest-save-payment-status").permitAll()
				.antMatchers("/api/get-access-token").permitAll()
				.antMatchers("/api/get-aadhaar-otp").permitAll()
				// all other requests need to be authenticated
				.anyRequest().authenticated().and().
				// make sure we use stateless session; session won't be used to
				// store user's state.
				exceptionHandling().authenticationEntryPoint(jwtAuthenticationEntryPoint).and().sessionManagement()
				.sessionCreationPolicy(SessionCreationPolicy.STATELESS);

		// Add a filter to validate the tokens with every request
		httpSecurity.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);
	}

	/**
	 * @Override protected void configure(HttpSecurity http) throws Exception {
	 *           http.csrf().disable().authorizeRequests()
	 *           .antMatchers("/**").permitAll()
	 *           .antMatchers("/swagger-ui.html").permitAll() ; }
	 */
	@Bean
	CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		configuration.setAllowedOrigins(Arrays.asList("*"));
		configuration.setAllowedMethods(Arrays.asList("GET", "POST", "OPTIONS"));
		configuration.addAllowedHeader("*");
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);
		return source;
	}

	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/*").allowedHeaders("*").allowedOrigins("*").allowedMethods("*")
						.allowCredentials(true);
			}
		};
	}
}