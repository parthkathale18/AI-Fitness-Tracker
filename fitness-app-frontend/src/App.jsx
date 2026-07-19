import { Box, Button, Typography } from "@mui/material";
import { BrowserRouter as Router, Navigate, Route, Routes, useLocation } from "react-router";
import { useContext } from "react";
import { useDispatch } from "react-redux";
import { useEffect, useState} from "react";
import { AuthContext } from "react-oauth2-code-pkce";
import { setCredentials } from "./store/authSlice";
import ActivityForm from "./components/ActivityForm";
import ActivityList from "./components/ActivityList";
import ActivityDetail from "./components/ActivityDetail";



const ActivitiesPage = () => {
   return (<Box component="section" sx={{ p: 2, border: '1px dashed grey' }}>
        <ActivityForm onActivityAdded={() => window.location.reload()} />
      <ActivityList />
    </Box>)
}


function App() {

  const { token, tokenData, logIn, logOut, isAuthenticated } = useContext(AuthContext);
  const dispatch = useDispatch();
  const [authReady, setAuthReady] = useState(false);

  useEffect(() => {
    if(token){
        dispatch(setCredentials({token, user: tokenData}));
        setAuthReady(true);
    }
  }, [token, tokenData, dispatch]);

  return (
    <Router>
      {!token ? ( 
        <Box 
        
         sx={{ display: 'flex', flexDirection: 'column', alignItems: 'center', justifyContent: 'center', height: '100vh' }}>
          <Typography variant="h4" align="center" sx={{ mt: 4, mb: 2 }}>
         Welcome to your AI Fitness Tracker 
        </Typography>

           <Typography variant="subtitle1" align="center" sx={{  mb: 3 }}>
         Please login to access your activities and AI recommendations.
        </Typography>

        <Button variant="contained" color="primary" size="large"
            onClick={() => {
              logIn();
            }}>LOGIN</Button>
        </Box>
            ) : (

          
                 <Box component="section" sx={{ p: 2, border: '1px dashed grey' }}>
                      <Button variant="contained" color="secondary" onClick={logOut}>
                LOGOUT
              </Button>
              
                   <Routes>
                    <Route path="/activities" element={<ActivitiesPage />} />
                    <Route path="/activities/:id" element={<ActivityDetail />} />

                    <Route path="/" element={token ? <Navigate to={"/activities"} replace /> : <div>Please log in</div>} />  
                   </Routes>
                 </Box>
            )}
     
    </Router>
  )
}

export default App
