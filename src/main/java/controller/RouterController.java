package controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;




import dao.DAOFactory;
import dao.INetworkDevicesDao;



import entities.Router;
import entities.Switch;
import form.addRouterForm;
import form.addSwitchForm;

import java.util.List;

@Controller
public class RouterController {

    private INetworkDevicesDao dao = DAOFactory.getDAOInstance(DAOFactory.TypeDAO.MySQL);

    @GetMapping(value = { "/", "/routers" })
    public String showAllRouters(Model model) {
        List<Router> list = dao.getAllRouters();
        model.addAttribute("allRouters", list);
        return "routersPage";
    }

    @GetMapping("/addRouter")
    public String showAddRouterPage(Model model) {
        model.addAttribute("addRouterForm", new addRouterForm());
        return "addRouterPage";
    }

    @PostMapping("/addRouter")
    public String addRouter(Model model, @ModelAttribute("addRouterForm") addRouterForm form) {
        dao.createRouter(
                form.getBrand(),
                form.getModel(),
                form.getPrice(),
                form.getPing(),
                form.getPort()
        );
        return "redirect:/routers";
    }

    @GetMapping("/switches")
    public String showAllSwitches(Model model) {
        List<Switch> list = dao.getAllSwitches();
        model.addAttribute("allSwitches", list);
        return "switchesPage";
    }

    @GetMapping("/addSwitch")
    public String showAddSwitchPage(Model model) {
        model.addAttribute("addSwitchForm", new addSwitchForm());
        return "addSwitchPage";
    }

    @PostMapping("/addSwitch")
    public String addSwitch(@ModelAttribute("addSwitchForm") addSwitchForm form) {
        dao.createSwitch(
                form.getBrand(),
                form.getModel(),
                form.getPrice(),
                form.getPortsCount(),
                form.isManaged()
        );
        return "redirect:/switches";
    }

    @GetMapping("/deleteDevice")
    public String showDeleteDevicePage() {
        return "deleteDevicePage";
    }

    @PostMapping("/deleteDevice")
    public String deleteDevice(@RequestParam("id") int id) {
        dao.deleteDevice(id);
        return "redirect:/routers";
    }

    @GetMapping("/badRouters")
    public String showBadRoutersPage() {
        return "searchBadRoutersPage";
    }

    @PostMapping("/badRouters")
    public String processBadRouters(@RequestParam("minPing") int minPing, Model model) {
        List<Router> list = dao.getBadRouters(minPing);
        model.addAttribute("allRouters", list);
        return "searchBadRoutersPage";
    }

    @GetMapping("/updatePing")
    public String showUpdatePingPage() {
        return "updatePingPage";
    }

    @PostMapping("/updatePing")
    public String processUpdatePing(@RequestParam("id") int id, @RequestParam("ping") int ping) {
        dao.updateRouterPing(id, ping);
        return "redirect:/routers";
    }
}