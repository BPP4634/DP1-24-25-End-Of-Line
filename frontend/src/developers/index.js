import { Table } from "reactstrap";
import useFetchState from "../util/useFetchState";
import '../static/css/developments/developments.css';

export default function DeveloperList() {
    const [developers] = useFetchState(
        [],
        `/api/v1/developers`
    )

    const imgnotfound = "https://cdn-icons-png.flaticon.com/512/48/48639.png"
    const developerList = developers.map((d) => <>
        <tr key={d.id}>
            <td className="text-center">{d.name}</td>
            <td className="text-center">{d.email} </td>
            <td className="text-center">
                <a href={d.url}>{d.url}</a>
            </td>
            <td className="text-center">
                <img src={d.properties.picUrl ? d.properties.picUrl : imgnotfound}
                    alt={d.name} width="50px" />
            </td>
        </tr>
    </>)

    return (
        <div>
            <div className="developments-page-container">
                <div className='vertically-centered'>
                <h1 className="text-center" style={{ color: 'white' }}>Developers</h1>
                <div>
                    <Table aria-label="clinics" className="mt-4">
                        <thead>
                            <tr>
                                <th className="text-center">Name</th>
                                <th className="text-center">E-mail</th>
                                <th className="text-center">URL</th>
                                <th className="text-center">Picture</th>
                            </tr>
                        </thead>
                        <tbody>{developerList}</tbody>
                    </Table>
                </div>
                </div>
            </div>
        </div>
    )
}
